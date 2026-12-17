package ru.yeahub.home.impl.data.mapper

import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.network_api.models.GetQuestionResponse

fun GetQuestionResponse.toDomain(): QuestionModel =
    QuestionModel(
        question = title,
        rating = rate,
        complexity = complexity,
    )
