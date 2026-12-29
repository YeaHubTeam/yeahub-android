package ru.yeahub.main.domain.repository

import ru.yeahub.main.domain.entity.MainInterviewModel

interface MainInterviewHistoryRepository {

    suspend fun getHistory(
        profileId: String,
        page: Int,
        limit: Int,
    ): List<MainInterviewModel>
}
