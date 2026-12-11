package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.domain.repository.HomeRepository

class GetHomeQuestionsUseCaseImpl(
    private val repository: HomeRepository,
) : GetHomeQuestionsUseCase {

    override suspend fun invoke(): List<QuestionModel> {
        return repository.getQuestions()
    }
}