package ru.yeahub.main.presentation.state

import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus

internal data class QuestionsData(
    val status: SectionStatus,
    val items: List<MainQuestionModel>,
)

internal data class CollectionsData(
    val status: SectionStatus,
    val items: List<MainCollectionModel>,
)

internal data class TrainerData(
    val status: SectionStatus,
    val trainer: MainTrainerModel?,
)

internal data class StatisticsData(
    val status: SectionStatus,
    val statistics: MainInterviewStatisticsModel?,
)

internal data class HistoryData(
    val status: SectionStatus,
    val items: List<MainInterviewModel>,
)
