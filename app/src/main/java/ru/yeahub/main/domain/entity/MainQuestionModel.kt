package ru.yeahub.main.domain.entity

data class MainQuestionModel(
    val id: Long,
    val title: String,
    val rate: Int?,
    val complexity: Long?,
)