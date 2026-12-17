package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel

fun QuestionModel.toUiModel(): QuestionUiModel =
    QuestionUiModel(
        question = question,
        rating = rating,
        complexity = complexity,
    )
