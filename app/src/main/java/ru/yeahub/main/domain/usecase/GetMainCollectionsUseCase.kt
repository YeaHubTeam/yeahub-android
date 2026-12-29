package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.repository.MainCollectionsRepository

private const val FIRST_PAGE = 1
private const val COLLECTIONS_LIMIT = 2

class GetMainCollectionsUseCase(
    private val repository: MainCollectionsRepository,
) {

    suspend operator fun invoke(): List<MainCollectionModel> {
        return repository.getCollections(
            page = FIRST_PAGE,
            limit = COLLECTIONS_LIMIT,
        )
    }
}