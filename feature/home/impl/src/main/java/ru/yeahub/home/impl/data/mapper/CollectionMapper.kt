package ru.yeahub.home.impl.data.mapper

import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.network_api.models.GetCollectionResponse

fun GetCollectionResponse.toDomain(): CollectionModel =
    CollectionModel(
        imageRes = imageSrc,
        tags = keywords,
        title = title,
        isFree = isFree,
        questionsCount = questionsCount,
        additionalTags = specializations.map { it.title },
    )
