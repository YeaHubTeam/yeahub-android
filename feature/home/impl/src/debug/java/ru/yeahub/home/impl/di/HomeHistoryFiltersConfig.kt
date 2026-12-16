package ru.yeahub.home.impl.di

import ru.yeahub.home.impl.data.remote.InterviewHistoryFilters


internal fun homeHistoryFilters(): InterviewHistoryFilters? =
    InterviewHistoryFilters(
        startAfter = "2024-01-01T00:00:00Z",
        startBefore = "2026-12-31T23:59:59Z",
        fullCount = 20,
        successCount = 15,
        skills = listOf("Kotlin"),
    )