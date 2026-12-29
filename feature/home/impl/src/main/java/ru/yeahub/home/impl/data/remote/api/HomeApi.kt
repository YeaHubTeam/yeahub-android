package ru.yeahub.home.impl.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query
import ru.yeahub.home.impl.data.remote.dto.ActiveTrainingResponse
import ru.yeahub.home.impl.data.remote.dto.InterviewHistoryResponse
import ru.yeahub.home.impl.data.remote.dto.InterviewStatsResponse
import ru.yeahub.network_api.models.GetCollectionsResponse

interface HomeApi {

    @GET("interview-preparation/quizzes/active/{profileId}")
    suspend fun getActiveTraining(
        @Path("profileId") profileId: String,
        @Header("Authorization") authorization: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 1,
    ): ActiveTrainingResponse

    @GET("interview-preparation/quizzes/history/{profileId}")
    suspend fun getInterviewHistory(
        @Path("profileId") profileId: String,
        @Header("Authorization") authorization: String,
        @Query("startAfter") startAfter: String,
        @Query("startBefore") startBefore: String,
        @Query("fullCount") fullCount: Int,
        @Query("successCount") successCount: Int,
        @Query("skills") skills: List<String>,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 4,
    ): InterviewHistoryResponse

    @GET("interview-preparation/stat/{profileId}")
    suspend fun getInterviewStats(
        @Path("profileId") profileId: String,
        @Header("Authorization") authorization: String,
    ): InterviewStatsResponse

    @GET("interview-preparation/progress/{profileId}")
    suspend fun getProgress(
        @Path("profileId") profileId: String,
        @Header("Authorization") authorization: String,
    ): Double

    @GET("collections/public")
    suspend fun getPublicCollections(
        @Query("page") page: Int,
        @Query("limit") limit: Int,
    ): GetCollectionsResponse
}