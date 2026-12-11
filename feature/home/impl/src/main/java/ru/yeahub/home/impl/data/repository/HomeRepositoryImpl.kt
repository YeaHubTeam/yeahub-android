package ru.yeahub.home.impl.data.repository

import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.api.HomeApi
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.domain.repository.HomeRepository
import ru.yeahub.network_api.ApiService

private const val HOME_QUESTION_LIMIT = 3
private const val SAMPLE_INTERVIEW_COUNT = 4

class HomeRepositoryImpl(
    private val apiService: ApiService,
    private val homeApi: HomeApi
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
        return InterviewTrainingModel(
            questionText = "Что такое Virtual DOM, и как он работает?",
            currentQuestionNumber = 10,
            totalQuestions = 45
        )
    }

    override suspend fun getInterviewHistory(): List<InterviewHistoryModel> {
        return (1..SAMPLE_INTERVIEW_COUNT).map { number ->
            InterviewHistoryModel(
                interviewDate = "2024-04-15T00:00:00Z",
                interviewNumber = number,
                positiveCount = 45,
                negativeCount = 15
            )
        }
    }

    override suspend fun getInterviewStats(): InterviewStatsModel {
        return InterviewStatsModel(
            chartPercent = 0.75f,
            total = 20,
            new = 50,
            inProcess = 120,
            studied = 12
        )
    }
}
