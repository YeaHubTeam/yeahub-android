package ru.yeahub.main.data.repository

import ru.yeahub.main.data.mapper.MainQuestionDataToDomainMapper
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.domain.repository.MainQuestionsRepository
import ru.yeahub.network_api.ApiService

class MainQuestionsRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainQuestionDataToDomainMapper,
) : MainQuestionsRepository {

    override suspend fun getQuestions(
        page: Int,
        limit: Int,
    ): List<MainQuestionModel> {
        val response = apiService.getQuestions(
            page = page,
            limit = limit,
        )

        return mapper.mapList(response)
    }
}