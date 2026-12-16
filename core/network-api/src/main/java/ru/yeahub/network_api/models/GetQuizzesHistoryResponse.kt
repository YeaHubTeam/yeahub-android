package ru.yeahub.network_api.models

data class GetQuizzesHistoryResponse(
    val data: List<Quiz>,
) {
    data class Quiz(
        val id: String,
        val startDate: String,
        val quizNumber: Int?,
        val fullCount: Int?,
        val successCount: Int?,
    )
}
