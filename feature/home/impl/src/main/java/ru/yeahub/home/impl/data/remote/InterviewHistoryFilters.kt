package ru.yeahub.home.impl.data.remote

data class InterviewHistoryFilters(
    val startAfter: String,
    val startBefore: String,
    val fullCount: Int,
    val successCount: Int,
    val skills: List<String>,
)