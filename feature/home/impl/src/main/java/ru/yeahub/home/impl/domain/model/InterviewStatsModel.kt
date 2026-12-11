package ru.yeahub.home.impl.domain.model

data class InterviewStatsModel(
    val chartPercent: Float,
    val total: Int,
    val new: Int,
    val inProcess: Int,
    val studied: Int
)