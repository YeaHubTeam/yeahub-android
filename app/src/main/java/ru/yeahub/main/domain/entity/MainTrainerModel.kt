package ru.yeahub.main.domain.entity

data class MainTrainerModel(
    val quizId: String,
    val question: String,
    val currentQuestion: Int,
    val questionsCount: Int,
)
