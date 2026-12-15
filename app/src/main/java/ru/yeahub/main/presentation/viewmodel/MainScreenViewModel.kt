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
) : ViewModel() {

    private val _screenState = MutableStateFlow(mapper.getScreenState())
    val screenState: StateFlow<MainScreenState> = _screenState.asStateFlow()

    private val _commands = MutableSharedFlow<MainScreenCommand>()
    val commands: SharedFlow<MainScreenCommand> = _commands.asSharedFlow()

    private var questionsJob: Job? = null

    init {
        loadQuestions()
    }

    fun onEvent(event: MainScreenEvent) {
        when (event) {
            MainScreenEvent.RetryQuestions -> loadQuestions()

            MainScreenEvent.Todo -> viewModelScope.launch {
                _commands.emit(MainScreenCommand.Todo)
            }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadQuestions() {
        if (questionsJob?.isActive == true) return

        questionsJob = viewModelScope.launch {
            updateQuestionsState(
                MainScreenState.Content.Questions(
                    status = SectionStatus.LOADING,
                ),
            )

            val questions = try {
                getMainQuestionsUseCase()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при загрузке вопросов")

                updateQuestionsState(
                    MainScreenState.Content.Questions(
                        status = SectionStatus.ERROR,
                    ),
                )
                return@launch
            }

            updateQuestionsState(
                mapper.getQuestionsState(questions),
            )
        }
    }

    private fun updateQuestionsState(
        questions: MainScreenState.Content.Questions,
    ) {
        _screenState.update { state ->
            when (state) {
                MainScreenState.Initial -> MainScreenState.Content(
                    questions = questions,
                )

                is MainScreenState.Content -> state.copy(
                    questions = questions,
                )
            }
        }
    }
}
