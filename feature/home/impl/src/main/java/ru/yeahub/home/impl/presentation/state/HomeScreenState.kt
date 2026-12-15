package ru.yeahub.home.impl.presentation.state

import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel

data class HomeScreenState(
    val training: SectionState<InterviewTrainingUiModel> = SectionState.Loading,

    val interviewStats: SectionState<InterviewStatsUiModel> = SectionState.Loading,

    val questions: SectionState<List<QuestionUiModel>> = SectionState.Loading,

    val interviewHistory: SectionState<List<InterviewHistoryUiModel>> = SectionState.Loading,

    val collections: SectionState<List<CollectionUiModel>> = SectionState.Loading,
)
