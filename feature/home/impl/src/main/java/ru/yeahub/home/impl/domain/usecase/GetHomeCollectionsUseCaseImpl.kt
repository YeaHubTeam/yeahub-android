package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.repository.HomeRepository

class GetHomeCollectionsUseCaseImpl(
    private val repository: HomeRepository,
) : GetHomeCollectionsUseCase {

    override suspend fun invoke(): List<CollectionModel> {
        return repository.getCollections()
    }
}
