package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.repository.HomeRepository

class GetHomeActiveTrainingUseCaseImpl(
    private val repository: HomeRepository,
) : GetHomeActiveTrainingUseCase {

    override suspend fun invoke(): InterviewTrainingModel {
        return repository.getActiveTraining()
    }
}
