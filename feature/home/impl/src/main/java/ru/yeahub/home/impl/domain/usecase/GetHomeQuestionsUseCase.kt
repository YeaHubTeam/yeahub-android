package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.QuestionModel

interface GetHomeQuestionsUseCase {
    suspend operator fun invoke(): List<QuestionModel>
}