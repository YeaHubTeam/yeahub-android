package ru.yeahub.home.impl.domain.model

data class CollectionModel(
    val imageRes: String?,
    val tags: List<String>?,
    val title: String,
    val isFree: Boolean,
    val questionsCount: Int,
    val additionalTags: List<String>?,
)