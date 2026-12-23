package ru.yeahub.main.domain.entity

data class MainInterviewStatisticsModel(
    val progress: Double,
    val total: Int,
    val new: Int,
    val inProgress: Int,
    val learned: Int,
)
