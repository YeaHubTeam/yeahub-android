package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel

private val isoDate = Regex("""(\d{4})-(\d{2})-(\d{2})(?:T.*)?""")

fun InterviewHistoryModel.toUiModel(): InterviewHistoryUiModel =
    InterviewHistoryUiModel(
        interviewDate = isoDate.matchEntire(interviewDate)?.destructured?.let { (year, month, day) ->
            "$day/$month/$year"
        } ?: interviewDate,
        interviewNumber = interviewNumber?.toString(),
        positiveCount = positiveCount,
        negativeCount = negativeCount,
    )
