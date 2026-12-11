package ru.yeahub.home.impl.presentation.model

data class QuestionUiModel(
    val question: String,
    val rating: Int?,
    val complexity: Long?
)
