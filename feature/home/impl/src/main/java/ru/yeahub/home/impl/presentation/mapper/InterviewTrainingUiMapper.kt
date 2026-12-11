package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel

fun InterviewTrainingModel.toUiModel(): InterviewTrainingUiModel =
    InterviewTrainingUiModel(
        questionText = questionText,
        currentQuestionNumber = currentQuestionNumber,
        totalQuestions = totalQuestions,
    )
