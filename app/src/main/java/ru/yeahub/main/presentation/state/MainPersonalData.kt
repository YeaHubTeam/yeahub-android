package ru.yeahub.main.presentation.state

import ru.yeahub.main.domain.entity.MainProfileModel

internal data class MainPersonalData(
    val profile: MainProfileModel?,
    val trainer: TrainerData?,
    val statistics: StatisticsData?,
    val history: HistoryData?,
)
