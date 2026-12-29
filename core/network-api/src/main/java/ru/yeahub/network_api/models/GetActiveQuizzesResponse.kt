package ru.yeahub.network_api.models

data class GetActiveQuizzesResponse(
    val data: List<Quiz>,
) {
    data class Quiz(
        val id: String,
        val fullCount: Int?,
        val questions: List<Question>?,
        val response: Response?,
    )

    data class Question(
        val id: Long,
        val title: String,
    )

    data class Response(
        val answers: List<Answer>,
    )

    data class Answer(
        val questionId: Long,
        val questionTitle: String?,
        val answer: String?,
    )
}
