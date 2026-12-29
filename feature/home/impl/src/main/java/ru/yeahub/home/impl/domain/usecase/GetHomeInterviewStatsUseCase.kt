package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewStatsModel

interface GetHomeInterviewStatsUseCase {
    suspend operator fun invoke(): InterviewStatsModel
}
