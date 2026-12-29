package ru.yeahub.main.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import ru.yeahub.main.domain.entity.MainProfileModel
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
import ru.yeahub.main.presentation.state.CollectionsData
import ru.yeahub.main.presentation.state.HistoryData
import ru.yeahub.main.presentation.state.MainPersonalData
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.state.QuestionsData
import ru.yeahub.main.presentation.state.StatisticsData
import ru.yeahub.main.presentation.state.TrainerData
import timber.log.Timber

class MainScreenViewModel(
    mapper: MainScreenMapper,
    private val sessions: Flow<MainSession>,
    private val getMainTrainerUseCase: GetMainTrainerUseCase,
    private val getMainProfileUseCase: GetMainProfileUseCase,
    private val getMainQuestionsUseCase: GetMainQuestionsUseCase,
    private val getMainCollectionsUseCase: GetMainCollectionsUseCase,
    private val getMainInterviewHistoryUseCase: GetMainInterviewHistoryUseCase,
    private val getMainInterviewStatisticsUseCase: GetMainInterviewStatisticsUseCase,
) : ViewModel() {

    private val questions = MutableStateFlow(QuestionsData(SectionStatus.LOADING, emptyList()))
    private val collections = MutableStateFlow(CollectionsData(SectionStatus.LOADING, emptyList()))
    private val profile = MutableStateFlow<MainProfileModel?>(null)
    private val trainer = MutableStateFlow<TrainerData?>(null)
    private val statistics = MutableStateFlow<StatisticsData?>(null)
    private val history = MutableStateFlow<HistoryData?>(null)
    private val isRefreshing = MutableStateFlow(false)

    private val personalData = combine(profile, trainer, statistics, history, ::MainPersonalData)

    val screenState: StateFlow<MainScreenState> = combine(
        questions,
        collections,
        personalData,
        isRefreshing,
        mapper::getScreenState,
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = MainScreenState.Initial,
    )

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
        profile.value = null
        trainer.value = null
        statistics.value = null
        history.value = null
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadProfile() {
        if (!session.isAuthorized || profileJob?.isActive == true) return

        profileJob = viewModelScope.launch {
            val loadedProfile = try {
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
                loadedProfile != null -> loadedProfile.activeProfileId
                else -> activeProfileId
            }
            if (id != activeProfileId) clearPersonalSections()
            profile.value = loadedProfile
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
            isRefreshing.value = true
            try {
                loadQuestions()
                loadCollections()
                loadProfile()
                profileJob?.join()
                listOfNotNull(questionsJob, collectionsJob, trainerJob, statisticsJob, historyJob).joinAll()
            } finally {
                isRefreshing.value = false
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

    private fun loadQuestions() {
        if (questionsJob?.isActive != true) {
            questionsJob = loadSection(
                onError = { questions.value = QuestionsData(SectionStatus.ERROR, emptyList()) },
            ) {
                questions.value = QuestionsData(SectionStatus.LOADING, emptyList())
                val items = getMainQuestionsUseCase()
                ensureActive()
                questions.value = QuestionsData(SectionStatus.CONTENT, items)
            }
        }
    }

    private fun loadCollections() {
        if (collectionsJob?.isActive != true) {
            collectionsJob = loadSection(
                onError = { collections.value = CollectionsData(SectionStatus.ERROR, emptyList()) },
            ) {
                collections.value = CollectionsData(SectionStatus.LOADING, emptyList())
                val items = getMainCollectionsUseCase()
                ensureActive()
                collections.value = CollectionsData(SectionStatus.CONTENT, items)
            }
        }
    }

    private fun loadTrainer() {
        val profileId = activeProfileId
        if (profileId != null && trainerJob?.isActive != true) {
            trainerJob = loadSection(
                onError = { trainer.value = TrainerData(SectionStatus.ERROR, null) },
                onAccessDenied = { trainer.value = null },
            ) {
                trainer.value = TrainerData(SectionStatus.LOADING, null)
                val quiz = getMainTrainerUseCase(profileId)
                ensureActive()
                trainer.value = TrainerData(SectionStatus.CONTENT, quiz)
            }
        }
    }

    private fun loadStatistics() {
        val profileId = activeProfileId
        if (profileId != null && statisticsJob?.isActive != true) {
            statisticsJob = loadSection(
                onError = { statistics.value = StatisticsData(SectionStatus.ERROR, null) },
                onAccessDenied = { statistics.value = null },
            ) {
                statistics.value = StatisticsData(SectionStatus.LOADING, null)
                val data = getMainInterviewStatisticsUseCase(profileId)
                ensureActive()
                statistics.value = StatisticsData(SectionStatus.CONTENT, data)
            }
        }
    }

    private fun loadHistory() {
        val profileId = activeProfileId
        if (profileId != null && historyJob?.isActive != true) {
            historyJob = loadSection(
                onError = { history.value = HistoryData(SectionStatus.ERROR, emptyList()) },
                onAccessDenied = { history.value = null },
            ) {
                history.value = HistoryData(SectionStatus.LOADING, emptyList())
                val items = getMainInterviewHistoryUseCase(profileId)
                ensureActive()
                history.value = HistoryData(SectionStatus.CONTENT, items)
            }
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private fun loadSection(
        onError: () -> Unit,
        onAccessDenied: () -> Unit = onError,
        request: suspend CoroutineScope.() -> Unit,
    ): Job = viewModelScope.launch {
        try {
            request()
        } catch (e: CancellationException) {
            throw e
        } catch (_: MainAccessDeniedException) {
            ensureActive()
            onAccessDenied()
        } catch (e: Exception) {
            ensureActive()
            Timber.e(e, "Ошибка при загрузке секции главного экрана")
            onError()
        }
    }
}
