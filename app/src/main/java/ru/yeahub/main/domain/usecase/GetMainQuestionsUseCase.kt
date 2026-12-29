package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.domain.repository.MainQuestionsRepository

private const val FIRST_PAGE = 1
private const val QUESTIONS_LIMIT = 3

class GetMainQuestionsUseCase(
    private val repository: MainQuestionsRepository,
) {

    suspend operator fun invoke(): List<MainQuestionModel> {
        return repository.getQuestions(
            page = FIRST_PAGE,
            limit = QUESTIONS_LIMIT,
        )
    }
}