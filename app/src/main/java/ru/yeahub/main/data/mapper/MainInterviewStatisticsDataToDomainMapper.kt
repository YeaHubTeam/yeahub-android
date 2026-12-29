package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.network_api.models.GetProfileStatisticResponse

class MainInterviewStatisticsDataToDomainMapper {

    fun map(
        dto: GetProfileStatisticResponse,
        progress: Double,
    ): MainInterviewStatisticsModel {
        val counts = dto.questionsStat

        return MainInterviewStatisticsModel(
            progress = progress,
            total = counts.uniqueQuestionsCount,
            new = counts.unlearnedQuestionsCount,
            inProgress = counts.inProgressQuestionsCount,
            learned = counts.learnedQuestionsCount,
        )
    }
}
