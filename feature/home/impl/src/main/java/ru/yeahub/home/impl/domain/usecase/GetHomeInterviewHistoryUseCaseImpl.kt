package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.repository.HomeRepository

class GetHomeInterviewHistoryUseCaseImpl(
    private val repository: HomeRepository,
) : GetHomeInterviewHistoryUseCase {

    override suspend fun invoke(): List<InterviewHistoryModel> {
        return repository.getInterviewHistory()
    }
}
