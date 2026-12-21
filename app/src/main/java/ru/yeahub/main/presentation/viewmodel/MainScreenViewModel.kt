package ru.yeahub.main.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import ru.yeahub.main.domain.entity.MainSession
import ru.yeahub.main.domain.exception.MainAccessDeniedException
import ru.yeahub.main.domain.usecase.GetMainCollectionsUseCase
import ru.yeahub.main.domain.usecase.GetMainInterviewHistoryUseCase
import ru.yeahub.main.domain.usecase.GetMainInterviewStatisticsUseCase
import ru.yeahub.main.domain.usecase.GetMainProfileUseCase
import ru.yeahub.main.domain.usecase.GetMainQuestionsUseCase
import ru.yeahub.main.domain.usecase.GetMainTrainerUseCase
import ru.yeahub.main.presentation.intents.MainScreenCommand
import ru.yeahub.main.presentation.intents.MainScreenEvent
import ru.yeahub.main.presentation.mapper.MainScreenMapper
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import timber.log.Timber

class MainScreenViewModel(
    private val mapper: MainScreenMapper,
    private val sessions: Flow<MainSession>,
    private val getMainTrainerUseCase: GetMainTrainerUseCase,
    private val getMainProfileUseCase: GetMainProfileUseCase,
    private val getMainQuestionsUseCase: GetMainQuestionsUseCase,
    private val getMainCollectionsUseCase: GetMainCollectionsUseCase,
    private val getMainInterviewHistoryUseCase: GetMainInterviewHistoryUseCase,
    private val getMainInterviewStatisticsUseCase: GetMainInterviewStatisticsUseCase,
) : ViewModel() {

    private val _screenState = MutableStateFlow(mapper.getScreenState())
    val screenState: StateFlow<MainScreenState> = _screenState.asStateFlow()

    private val _commands = MutableSharedFlow<MainScreenCommand>()
    val commands: SharedFlow<MainScreenCommand> = _commands.asSharedFlow()

    private var questionsJob: Job? = null
    private var collectionsJob: Job? = null
    private var refreshJob: Job? = null
    private var profileJob: Job? = null
    private var trainerJob: Job? = null
    private var statisticsJob: Job? = null
    private var historyJob: Job? = null
    private var session = MainSession(isAuthorized = false)
    private var activeProfileId: String? = null

    init {
        loadQuestions()
        loadCollections()
        observeSession()
    }

    private fun observeSession() {
        viewModelScope.launch {
            sessions.collect { newSession ->
                if (session == newSession) return@collect

                session = newSession
                profileJob?.cancel()
                clearPersonalSections()
                if (session.isAuthorized) {
                    loadProfile()
                }
            }
        }
    }

    private fun clearPersonalSections() {
        trainerJob?.cancel()
        statisticsJob?.cancel()
        historyJob?.cancel()
        activeProfileId = null
        updateContent { it.withoutPersonalData() }
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadProfile() {
        if (!session.isAuthorized || profileJob?.isActive == true) return

        profileJob = viewModelScope.launch {
            val profile = try {
                getMainProfileUseCase()
            } catch (e: CancellationException) {
                throw e
            } catch (_: MainAccessDeniedException) {
                ensureActive()
                clearPersonalSections()
                return@launch
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при загрузке профиля")
                null
            }

            ensureActive()
            val suppliedProfileId = session.activeProfileId?.takeIf { it.isNotBlank() }
            val id = when {
                suppliedProfileId != null -> suppliedProfileId
                profile != null -> profile.activeProfileId
                else -> activeProfileId
            }
            if (id != activeProfileId) clearPersonalSections()
            updateContent { it.copy(avatarUrl = profile?.avatarUrl) }
            activeProfileId = id
            if (id != null) {
                loadTrainer()
                loadStatistics()
                loadHistory()
            }
        }
    }

    private fun refresh() {
        if (refreshJob?.isActive == true) return

        refreshJob = viewModelScope.launch {
            updateContent { it.copy(isRefreshing = true) }
            try {
                loadQuestions()
                loadCollections()
                loadProfile()
                profileJob?.join()
                listOfNotNull(questionsJob, collectionsJob, trainerJob, statisticsJob, historyJob).joinAll()
            } finally {
                updateContent { it.copy(isRefreshing = false) }
            }
        }
    }

    fun onEvent(event: MainScreenEvent) {
        when (event) {
            MainScreenEvent.Refresh -> refresh()
            MainScreenEvent.RetryTrainer -> loadTrainer()
            MainScreenEvent.RetryQuestions -> loadQuestions()
            MainScreenEvent.RetryCollections -> loadCollections()
            MainScreenEvent.RetryStatistics -> loadStatistics()
            MainScreenEvent.RetryHistory -> loadHistory()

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

    private fun loadTrainer() {
        val profileId = activeProfileId ?: return
        if (trainerJob?.isActive == true) return

        trainerJob = viewModelScope.launch {
            updateContent { it.copy(trainer = MainScreenState.Content.Trainer()) }
            val trainer = loadPersonalSection(
                errorState = MainScreenState.Content.Trainer(status = SectionStatus.ERROR),
            ) {
                mapper.getTrainerState(getMainTrainerUseCase(profileId))
            }
            ensureActive()
            updateContent { it.copy(trainer = trainer) }
        }
    }

    private fun loadStatistics() {
        val profileId = activeProfileId ?: return
        if (statisticsJob?.isActive == true) return

        statisticsJob = viewModelScope.launch {
            updateContent { it.copy(statistics = MainScreenState.Content.Statistics()) }
            val statistics = loadPersonalSection(
                errorState = MainScreenState.Content.Statistics(status = SectionStatus.ERROR),
            ) {
                mapper.getStatisticsState(getMainInterviewStatisticsUseCase(profileId))
            }
            ensureActive()
            updateContent { it.copy(statistics = statistics) }
        }
    }

    private fun loadHistory() {
        val profileId = activeProfileId ?: return
        if (historyJob?.isActive == true) return

        historyJob = viewModelScope.launch {
            updateContent { it.copy(history = MainScreenState.Content.History()) }
            val history = loadPersonalSection(
                errorState = MainScreenState.Content.History(status = SectionStatus.ERROR),
            ) {
                mapper.getHistoryState(getMainInterviewHistoryUseCase(profileId))
            }
            ensureActive()
            updateContent { it.copy(history = history) }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private suspend fun <T> loadPersonalSection(
        errorState: T,
        load: suspend () -> T,
    ): T? {
        return try {
            load()
        } catch (e: CancellationException) {
            throw e
        } catch (_: MainAccessDeniedException) {
            null
        } catch (e: Exception) {
            Timber.e(e, "Ошибка при загрузке персональной секции")
            errorState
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