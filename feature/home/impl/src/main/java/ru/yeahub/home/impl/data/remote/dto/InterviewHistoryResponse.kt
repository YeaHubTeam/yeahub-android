package ru.yeahub.home.impl.data.remote.dto

data class InterviewHistoryResponse(
    val data: List<InterviewHistoryItemDto>,
)

data class InterviewHistoryItemDto(
    val startDate: String,
    val endDate: String?,
    val quizNumber: Int?,
    val successCount: Int?,
    val fullCount: Int?,
    val response: TrainingAnswersDto? = null,
)