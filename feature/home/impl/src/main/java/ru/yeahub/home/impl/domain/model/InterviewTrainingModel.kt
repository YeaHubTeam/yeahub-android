package ru.yeahub.home.impl.domain.model

data class InterviewTrainingModel(
    val questionText: String,
    val currentQuestionNumber: Int,
    val totalQuestions: Int?
)