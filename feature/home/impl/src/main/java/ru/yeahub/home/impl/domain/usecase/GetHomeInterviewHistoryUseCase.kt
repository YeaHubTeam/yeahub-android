package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewHistoryModel

interface GetHomeInterviewHistoryUseCase {
    suspend operator fun invoke(): List<InterviewHistoryModel>
}
