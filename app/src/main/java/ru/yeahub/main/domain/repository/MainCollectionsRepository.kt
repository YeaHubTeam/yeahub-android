package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainCollectionModel

interface MainCollectionsRepository {

    suspend fun getCollections(
        page: Int,
        limit: Int,
    ): List<MainCollectionModel>
}