package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel

interface MainInterviewStatisticsRepository {

    suspend fun getStatistics(profileId: String): MainInterviewStatisticsModel
}
