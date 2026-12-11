package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel

fun InterviewStatsModel.toUiModel(): InterviewStatsUiModel =
    InterviewStatsUiModel(
        chartPercent = chartPercent,
        total = total,
        new = new,
        inProcess = inProcess,
        studied = studied,
    )
