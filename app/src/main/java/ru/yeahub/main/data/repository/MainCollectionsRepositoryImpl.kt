package ru.yeahub.main.data.repository

import ru.yeahub.main.data.mapper.MainCollectionDataToDomainMapper
import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.repository.MainCollectionsRepository
import ru.yeahub.network_api.ApiService

class MainCollectionsRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainCollectionDataToDomainMapper,
) : MainCollectionsRepository {

    override suspend fun getCollections(
        page: Int,
        limit: Int,
    ): List<MainCollectionModel> {
        val response = apiService.getPublicCollections(
            page = page,
            limit = limit,
        )

        return mapper.mapList(response)
    }
}