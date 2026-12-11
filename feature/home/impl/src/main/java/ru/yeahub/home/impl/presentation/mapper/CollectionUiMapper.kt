package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.ui.R as CoreUiR

fun CollectionModel.toUiModel(): CollectionUiModel =
    CollectionUiModel(
        imageRes = CoreUiR.drawable.product_image,
        imageUrl = imageRes,
        tags = tags.orEmpty(),
        title = title,
        isForParticipants = !isFree,
        questionsCount = questionsCount,
        additionalTags = additionalTags.orEmpty(),
    )
