package ru.yeahub.home.impl.data.remote.dto


data class ActiveTrainingResponse(
    val data: List<List<ActiveQuizDto>>,
)

data class ActiveQuizDto(
    val fullCount: Int?,
    val questions: List<TrainingQuestionDto>?,
    val response: TrainingAnswersDto?,
)

data class TrainingQuestionDto(
    val id: Long,
    val title: String,
)

data class TrainingAnswersDto(
    val answers: List<TrainingAnswerDto>,
)

data class TrainingAnswerDto(
    val questionId: Long,
    val answer: String?,
)