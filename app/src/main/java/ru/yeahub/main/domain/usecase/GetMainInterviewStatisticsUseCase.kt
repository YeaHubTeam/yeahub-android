package ru.yeahub.main.domain.usecase

import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.main.domain.repository.MainInterviewStatisticsRepository

class GetMainInterviewStatisticsUseCase(
    private val repository: MainInterviewStatisticsRepository,
) {

    suspend operator fun invoke(profileId: String): MainInterviewStatisticsModel {
        require(profileId.isNotBlank())

        return repository.getStatistics(profileId)
    }
}
