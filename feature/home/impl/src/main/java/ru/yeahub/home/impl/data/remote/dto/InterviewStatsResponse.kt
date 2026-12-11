package ru.yeahub.home.impl.data.remote.dto


data class InterviewStatsResponse(
    val questionsStat: QuestionStatsDto,
)

data class QuestionStatsDto(
    val uniqueQuestionsCount: Int,
    val unlearnedQuestionsCount: Int,
    val inProgressQuestionsCount: Int,
    val learnedQuestionsCount: Int,
)