package ru.yeahub.home.impl.domain.model

data class InterviewHistoryModel(
    val interviewDate: String,
    val interviewNumber: Int?,
    val positiveCount: Int?,
    val negativeCount: Int?
)