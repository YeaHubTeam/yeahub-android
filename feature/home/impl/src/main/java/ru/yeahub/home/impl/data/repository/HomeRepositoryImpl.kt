package ru.yeahub.home.impl.data.repository

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.InterviewHistoryFilters
import ru.yeahub.home.impl.data.remote.api.HomeApi
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.domain.repository.HomeRepository
import ru.yeahub.network_api.ApiService
import ru.yeahub.home.impl.data.session.HomeSession
import ru.yeahub.home.impl.domain.exception.HomeSectionUnavailableException

private const val HOME_QUESTION_LIMIT = 3

class HomeRepositoryImpl(
    private val apiService: ApiService,
    private val homeApi: HomeApi,
    private val session: HomeSession?,
    private val historyFilters: InterviewHistoryFilters?
) : HomeRepository {

    override suspend fun getQuestions(): List<QuestionModel> {
        val response = apiService.getQuestions(page = 1, limit = HOME_QUESTION_LIMIT)
        return response.data.map { it.toDomain() }
    }

    override suspend fun getCollections(): List<CollectionModel> {
        val response = homeApi.getPublicCollections(1, 2)
        return response.data.map { it.toDomain() }
    }

    override suspend fun getActiveTraining(): InterviewTrainingModel {
        val currentSession = requireSession()

        val response = homeApi.getActiveTraining(
            profileId = currentSession.profileId,
            authorization = currentSession.authorization,
        )

        return response.toDomain()
            ?: throw HomeSectionUnavailableException("Нет активной тренировки")
    }

    override suspend fun getInterviewHistory(): List<InterviewHistoryModel> {
        val currentSession = requireSession()

        val filters = historyFilters
            ?: throw HomeSectionUnavailableException("Нет фильтров истории")

        val response = homeApi.getInterviewHistory(
            profileId = currentSession.profileId,
            authorization = currentSession.authorization,
            startAfter = filters.startAfter,
            startBefore = filters.startBefore,
            fullCount = filters.fullCount,
            successCount = filters.successCount,
            skills = filters.skills,
        )

        return response.data.map { it.toDomain() }
    }

    override suspend fun getInterviewStats(): InterviewStatsModel {
        val currentSession = requireSession()

        return coroutineScope {
            val stats = async {
                homeApi.getInterviewStats(
                    profileId = currentSession.profileId,
                    authorization = currentSession.authorization,
                )
            }

            val progress = async {
                homeApi.getProgress(
                    profileId = currentSession.profileId,
                    authorization = currentSession.authorization,
                )
            }

            stats.await().toDomain(progress.await())
        }
    }

    private fun requireSession(): HomeSession {
        return session
            ?: throw HomeSectionUnavailableException("Нет сессии пользователя")
    }
}
