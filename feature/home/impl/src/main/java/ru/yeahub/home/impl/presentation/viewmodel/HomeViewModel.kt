package ru.yeahub.home.impl.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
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
import ru.yeahub.home.impl.presentation.mapper.toUiModel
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
) : ViewModel() {

    private val _state = MutableStateFlow(HomeScreenState())
    val state: StateFlow<HomeScreenState> = _state.asStateFlow()

    private val _command = MutableSharedFlow<HomeScreenCommand>()
    val command: SharedFlow<HomeScreenCommand> = _command.asSharedFlow()


    init {
        HomeSection.entries.forEach(::loadHomeSection)
    }

    private fun loadTraining() {
        loadSection(
            section = HomeSection.TRAINING,
            load = {
                getActiveTraining().toUiModel()
            },
            reduce = { result ->
                copy(training = result)
            },
        )
    }

    private fun loadInterviewStats() {
        loadSection(
            section = HomeSection.INTERVIEW_STATS,
            load = {
                getInterviewStats().toUiModel()
            },
            reduce = { result ->
                copy(interviewStats = result)
            },
        )
    }

    private fun loadQuestions() {
        loadSection(
            section = HomeSection.QUESTIONS,
            load = {
                getQuestions().map { it.toUiModel() }
            },
            reduce = { result ->
                copy(questions = result)
            },
        )
    }


    private fun loadInterviewHistory() {
        loadSection(
            section = HomeSection.INTERVIEW_HISTORY,
            load = {
                getInterviewHistory().map { it.toUiModel() }
            },
            reduce = { result ->
                copy(interviewHistory = result)
            },
        )
    }


    private fun loadCollections() {
        loadSection(
            section = HomeSection.COLLECTIONS,
            load = {
                getCollections().map { it.toUiModel() }
            },
            reduce = { result ->
                copy(collections = result)
            },
        )
    }


    private fun loadHomeSection(section: HomeSection) {
        when (section) {
            HomeSection.TRAINING -> loadTraining()
            HomeSection.INTERVIEW_STATS -> loadInterviewStats()
            HomeSection.QUESTIONS -> loadQuestions()
            HomeSection.INTERVIEW_HISTORY -> loadInterviewHistory()
            HomeSection.COLLECTIONS -> loadCollections()
        }
    }


    private fun retrySection(section: HomeSection) {
        val sectionState = _state.value.getSectionState(section)

        if (sectionState is SectionState.Error) {
            loadHomeSection(section)
        }
    }

    private fun <T> loadSection(
        section: HomeSection,
        load: suspend () -> T,
        reduce: HomeScreenState.(SectionState<T>) -> HomeScreenState
    ) {
        viewModelScope.launch {
            _state.update {
                it.reduce(SectionState.Loading)
            }

            val result: SectionState<T> = try {
                SectionState.Content(load())
            } catch (e: HomeSectionUnavailableException) {
                Log.i(TAG, "Секция $section недоступна: ${e.message}")
                SectionState.Error
            } catch (e: IOException) {
                Log.e(TAG, "Ошибка загрузки $section", e)
                SectionState.Error
            } catch (e: HttpException) {
                Log.e(TAG, "Ошибка HTTP ${e.code()} при загрузке $section", e)
                SectionState.Error
            }

            _state.update {
                it.reduce(result)
            }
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
        const val TAG = "HomeViewModel"
    }

}
