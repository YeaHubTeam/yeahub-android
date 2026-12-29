package ru.yeahub.home.impl.domain.repository

import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel

interface HomeRepository {
    suspend fun getQuestions(): List<QuestionModel>

    suspend fun getCollections(): List<CollectionModel>

    suspend fun getActiveTraining(): InterviewTrainingModel

    suspend fun getInterviewHistory(): List<InterviewHistoryModel>

    suspend fun getInterviewStats(): InterviewStatsModel
}