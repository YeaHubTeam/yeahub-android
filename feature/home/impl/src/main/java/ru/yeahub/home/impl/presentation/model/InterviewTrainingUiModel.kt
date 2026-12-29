package ru.yeahub.home.impl.presentation.model

data class InterviewTrainingUiModel(
    val questionText: String,
    val currentQuestionNumber: Int,
    val totalQuestions: Int?
)
