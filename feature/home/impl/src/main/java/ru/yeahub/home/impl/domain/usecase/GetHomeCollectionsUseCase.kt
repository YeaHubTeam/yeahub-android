package ru.yeahub.home.impl.domain.usecase

import ru.yeahub.home.impl.domain.model.CollectionModel

interface GetHomeCollectionsUseCase {
    suspend operator fun invoke(): List<CollectionModel>
}
