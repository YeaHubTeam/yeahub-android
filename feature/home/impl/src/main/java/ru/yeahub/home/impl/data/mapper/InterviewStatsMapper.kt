package ru.yeahub.home.impl.data.mapper

import ru.yeahub.home.impl.data.remote.dto.InterviewStatsResponse
import ru.yeahub.home.impl.domain.model.InterviewStatsModel

private const val FULL_PROGRESS_PERCENT = 100.0

fun InterviewStatsResponse.toDomain(
    progressPercent: Double,
): InterviewStatsModel {
    val progress = (progressPercent / FULL_PROGRESS_PERCENT)
        .coerceIn(0.0, 1.0)
        .toFloat()

    return InterviewStatsModel(
        chartPercent = progress,
        total = questionsStat.uniqueQuestionsCount,
        new = questionsStat.unlearnedQuestionsCount,
        inProcess = questionsStat.inProgressQuestionsCount,
        studied = questionsStat.learnedQuestionsCount,
    )
}