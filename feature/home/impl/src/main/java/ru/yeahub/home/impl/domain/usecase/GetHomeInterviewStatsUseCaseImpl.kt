package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.repository.HomeRepository

class GetHomeInterviewStatsUseCaseImpl(
    private val repository: HomeRepository,
) : GetHomeInterviewStatsUseCase {

    override suspend fun invoke(): InterviewStatsModel {
        return repository.getInterviewStats()
    }
}
