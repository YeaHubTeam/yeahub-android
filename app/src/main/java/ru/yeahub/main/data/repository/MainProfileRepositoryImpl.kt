package ru.yeahub.main.data.repository

import ru.yeahub.main.data.mapper.MainProfileDataToDomainMapper
import ru.yeahub.main.domain.entity.MainProfileModel
import ru.yeahub.main.domain.repository.MainProfileRepository
import ru.yeahub.network_api.ApiService

class MainProfileRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainProfileDataToDomainMapper,
) : MainProfileRepository {

    override suspend fun getProfile(): MainProfileModel = personalRequest {
        mapper.map(apiService.getAuthProfile())
    }
}
