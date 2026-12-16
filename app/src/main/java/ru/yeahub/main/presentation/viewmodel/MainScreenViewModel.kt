package ru.yeahub.main.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.yeahub.main.domain.usecase.GetMainCollectionsUseCase
import ru.yeahub.main.domain.usecase.GetMainQuestionsUseCase
import ru.yeahub.main.presentation.intents.MainScreenCommand
import ru.yeahub.main.presentation.intents.MainScreenEvent
import ru.yeahub.main.presentation.mapper.MainScreenMapper
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import timber.log.Timber

class MainScreenViewModel(
    private val mapper: MainScreenMapper,
    private val getMainQuestionsUseCase: GetMainQuestionsUseCase,
    private val getMainCollectionsUseCase: GetMainCollectionsUseCase,
) : ViewModel() {

    private val _screenState = MutableStateFlow(mapper.getScreenState())
    val screenState: StateFlow<MainScreenState> = _screenState.asStateFlow()

    private val _commands = MutableSharedFlow<MainScreenCommand>()
    val commands: SharedFlow<MainScreenCommand> = _commands.asSharedFlow()

    private var questionsJob: Job? = null
    private var collectionsJob: Job? = null

    init {
        loadQuestions()
        loadCollections()
    }

    fun onEvent(event: MainScreenEvent) {
        when (event) {
            MainScreenEvent.RetryQuestions -> loadQuestions()
            MainScreenEvent.RetryCollections -> loadCollections()

            MainScreenEvent.Todo -> viewModelScope.launch {
                _commands.emit(MainScreenCommand.Todo)
            }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadQuestions() {
        if (questionsJob?.isActive == true) return

        questionsJob = viewModelScope.launch {
            updateContent {
                it.copy(questions = MainScreenState.Content.Questions())
            }

            val questions = try {
                mapper.getQuestionsState(getMainQuestionsUseCase())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при загрузке вопросов")
                MainScreenState.Content.Questions(
                    status = SectionStatus.ERROR,
                )
            }

            updateContent { it.copy(questions = questions) }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadCollections() {
        if (collectionsJob?.isActive == true) return

        collectionsJob = viewModelScope.launch {
            updateContent {
                it.copy(collections = MainScreenState.Content.Collections())
            }

            val collections = try {
                mapper.getCollectionsState(getMainCollectionsUseCase())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при загрузке коллекций")
                MainScreenState.Content.Collections(
                    status = SectionStatus.ERROR,
                )
            }

            updateContent { it.copy(collections = collections) }
        }
    }

    private fun updateContent(
        transform: (MainScreenState.Content) -> MainScreenState.Content,
    ) {
        _screenState.update { state ->
            val content = when (state) {
                MainScreenState.Initial -> MainScreenState.Content()
                is MainScreenState.Content -> state
            }

            transform(content)
        }
    }
}