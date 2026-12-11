package ru.yeahub.home.impl.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.yeahub.home.impl.domain.usecase.GetHomeActiveTrainingUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeCollectionsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewHistoryUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeInterviewStatsUseCase
import ru.yeahub.home.impl.domain.usecase.GetHomeQuestionsUseCase
import ru.yeahub.home.impl.presentation.demo.HomeDemoData
import ru.yeahub.home.impl.presentation.state.HomeScreenState

class HomeViewModel(
    private val getQuestions: GetHomeQuestionsUseCase,
    private val getCollections: GetHomeCollectionsUseCase,
    private val getActiveTraining: GetHomeActiveTrainingUseCase,
    private val getInterviewHistory: GetHomeInterviewHistoryUseCase,
    private val getInterviewStats: GetHomeInterviewStatsUseCase,
) : ViewModel() {
    val state: StateFlow<HomeScreenState> = MutableStateFlow<HomeScreenState>(HomeDemoData.content).asStateFlow()
}
