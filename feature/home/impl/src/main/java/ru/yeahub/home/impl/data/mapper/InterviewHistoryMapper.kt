package ru.yeahub.home.impl.data.mapper

import ru.yeahub.home.impl.data.remote.dto.InterviewHistoryItemDto
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel

fun InterviewHistoryItemDto.toDomain(): InterviewHistoryModel {
    val answers = response?.answers
    return InterviewHistoryModel(
        interviewDate = startDate,
        interviewNumber = quizNumber,
        positiveCount = answers?.count { it.answer == "KNOWN" },
        negativeCount = answers?.count { it.answer == "UNKNOWN" },
    )
}
