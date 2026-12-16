package ru.yeahub.main.data.repository

import ru.yeahub.main.data.mapper.MainInterviewDataToDomainMapper
import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.domain.repository.MainInterviewHistoryRepository
import ru.yeahub.network_api.ApiService

class MainInterviewHistoryRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainInterviewDataToDomainMapper,
) : MainInterviewHistoryRepository {

    override suspend fun getHistory(
        profileId: String,
        page: Int,
        limit: Int,
    ): List<MainInterviewModel> = personalRequest {
        val response = apiService.getQuizzesHistory(
            profileId = profileId,
            page = page,
            limit = limit,
        )

        mapper.mapList(response)
    }
}
