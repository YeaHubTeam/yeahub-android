package ru.yeahub.main.data.repository

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import ru.yeahub.main.data.mapper.MainInterviewStatisticsDataToDomainMapper
import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.main.domain.repository.MainInterviewStatisticsRepository
import ru.yeahub.network_api.ApiService

class MainInterviewStatisticsRepositoryImpl(
    private val apiService: ApiService,
    private val mapper: MainInterviewStatisticsDataToDomainMapper,
) : MainInterviewStatisticsRepository {

    override suspend fun getStatistics(profileId: String): MainInterviewStatisticsModel = personalRequest {
        coroutineScope {
            val statistics = async { apiService.getProfileStatistic(profileId) }
            val progress = async { apiService.getProfileProgress(profileId) }

            mapper.map(
                dto = statistics.await(),
                progress = progress.await(),
            )
        }
    }
}
