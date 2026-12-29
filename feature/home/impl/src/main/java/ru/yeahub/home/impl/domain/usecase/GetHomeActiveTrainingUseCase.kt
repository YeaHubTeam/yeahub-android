package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.InterviewTrainingModel

interface GetHomeActiveTrainingUseCase {
    suspend operator fun invoke(): InterviewTrainingModel
}
