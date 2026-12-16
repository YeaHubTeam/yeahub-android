package ru.yeahub.main.data.repository

import ru.yeahub.main.data.mapper.MainTrainerDataToDomainMapper
import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.main.domain.repository.MainTrainerRepository
import ru.yeahub.network_api.ApiService

private const val FIRST_PAGE = 1
private const val TRAINER_LIMIT = 1

class MainTrainerRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainTrainerDataToDomainMapper,
) : MainTrainerRepository {

    override suspend fun getTrainer(profileId: String): MainTrainerModel? = personalRequest {
        val response = apiService.getActiveQuizzes(
            profileId = profileId,
            page = FIRST_PAGE,
            limit = TRAINER_LIMIT,
        )
        mapper.map(response)
    }
}
