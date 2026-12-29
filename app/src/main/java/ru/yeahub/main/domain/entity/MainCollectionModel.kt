package ru.yeahub.main.domain.entity

data class MainCollectionModel(
    val id: Int,
    val title: String,
    val imageSrc: String?,
    val keywords: List<String>,
    val specializations: List<String>,
    val questionsCount: Int,
    val isFree: Boolean,
)