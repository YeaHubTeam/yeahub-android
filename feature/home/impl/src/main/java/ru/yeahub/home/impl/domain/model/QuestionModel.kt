package ru.yeahub.home.impl.domain.model

data class QuestionModel(
    val question: String,
    val rating: Int?,
    val complexity: Long?
)