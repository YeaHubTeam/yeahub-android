package ru.yeahub.network_api.models

data class GetProfileStatisticResponse(
    val questionsStat: QuestionStat,
) {
    data class QuestionStat(
        val uniqueQuestionsCount: Int,
        val learnedQuestionsCount: Int,
        val inProgressQuestionsCount: Int,
        val unlearnedQuestionsCount: Int,
    )
}
