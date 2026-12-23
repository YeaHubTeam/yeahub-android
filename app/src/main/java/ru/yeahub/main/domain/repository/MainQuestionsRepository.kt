package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainQuestionModel

interface MainQuestionsRepository {

    suspend fun getQuestions(
        page: Int,
        limit: Int,
    ): List<MainQuestionModel>
}