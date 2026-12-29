package ru.yeahub.home.impl.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import ru.yeahub.home.impl.domain.exception.HomeSectionUnavailableException
import ru.yeahub.home.impl.domain.usecase.GetHomeActiveTrainingUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeCollectionsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewHistoryUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewStatsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeQuestionsUseCase
import ru.yeahub.home.impl.presentation.intents.HomeScreenCommand
import ru.yeahub.home.impl.presentation.intents.HomeScreenEvent
import ru.yeahub.home.impl.presentation.mapper.HomeScreenMapper
import ru.yeahub.home.impl.presentation.state.HomeScreenState
import ru.yeahub.home.impl.presentation.state.HomeSection
import ru.yeahub.home.impl.presentation.state.SectionState
import java.io.IOException

class HomeViewModel(
    private val getQuestions: GetHomeQuestionsUseCase,
    private val getCollections: GetHomeCollectionsUseCase,
    private val getActiveTraining: GetHomeActiveTrainingUseCase,
    private val getInterviewHistory: GetHomeInterviewHistoryUseCase,
    private val getInterviewStats: GetHomeInterviewStatsUseCase,
    private val screenMapper: HomeScreenMapper,
) : ViewModel() {

    private val _command = MutableSharedFlow<HomeScreenCommand>()
    val command: SharedFlow<HomeScreenCommand> = _command.asSharedFlow()

    private val retryTriggers = HomeSection.entries.associateWith {
        MutableStateFlow(0)
    }

    private val trainingFlow = loadSection(HomeSection.TRAINING) { getActiveTraining() }
    private val interviewStatsFlow = loadSection(HomeSection.INTERVIEW_STATS) { getInterviewStats() }
    private val questionsFlow = loadSection(HomeSection.QUESTIONS) { getQuestions() }
    private val interviewHistoryFlow = loadSection(HomeSection.INTERVIEW_HISTORY) { getInterviewHistory() }
    private val collectionsFlow = loadSection(HomeSection.COLLECTIONS) { getCollections() }

    val state: StateFlow<HomeScreenState> = combine(
        trainingFlow,
        interviewStatsFlow,
        questionsFlow,
        interviewHistoryFlow,
        collectionsFlow,
        screenMapper::getScreenState,
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(stopTimeoutMillis = STOP_TIMEOUT_MILLIS),
        initialValue = HomeScreenState.Loading,
    )

    private fun <T> loadSection(
        section: HomeSection,
        load: suspend () -> T,
    ): Flow<SectionState<T>> {
        val request = flow<SectionState<T>> {
            emit(SectionState.Loading)
            emit(SectionState.Content(load()))
        }.catch { error ->
            when (error) {
                is CancellationException -> throw error
                is HomeSectionUnavailableException -> Log.i(TAG, "Секция $section недоступна: ${error.message}")
                is IOException -> Log.e(TAG, "Ошибка загрузки $section", error)
                is HttpException -> Log.e(TAG, "Ошибка HTTP ${error.code()} при загрузке $section", error)
                is Exception -> Log.e(TAG, "Непредвиденная ошибка загрузки $section", error)
                else -> throw error
            }
            emit(SectionState.Error)
        }

        return retryTriggers.getValue(section).transform {
            emitAll(request)
        }
    }

    private fun retrySection(section: HomeSection) {
        if (state.value.getSectionState(section) is SectionState.Error) {
            retryTriggers.getValue(section).update { it + 1 }
        }
    }

    fun onEvent(event: HomeScreenEvent) {
        when (event) {
            is HomeScreenEvent.OnProfileClick -> {
                sendCommand(HomeScreenCommand.NavigateToProfile)
            }

            is HomeScreenEvent.OnTrainingClick -> {
                sendCommand(HomeScreenCommand.NavigateToTraining)
            }

            is HomeScreenEvent.OnStartInterviewClick -> {
                sendCommand(HomeScreenCommand.NavigateToInterview)
            }

            is HomeScreenEvent.OnQuestionsClick -> {
                sendCommand(HomeScreenCommand.NavigateToQuestions)
            }

            is HomeScreenEvent.OnInterviewHistoryClick -> {
                sendCommand(HomeScreenCommand.NavigateToInterviewHistory)
            }

            is HomeScreenEvent.OnCollectionsClick -> {
                sendCommand(HomeScreenCommand.NavigateToCollections)
            }

            is HomeScreenEvent.OnRetryClick -> {
                retrySection(event.section)
            }
        }
    }

    private fun sendCommand(command: HomeScreenCommand) {
        viewModelScope.launch {
            _command.emit(command)
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5000L
        const val TAG = "HomeViewModel"
    }
}
