package ru.yeahub.main.domain.entity

data class MainInterviewModel(
    val id: String,
    val startDate: String,
    val number: Int?,
    val correctAnswers: Int?,
    val incorrectAnswers: Int?,
)
