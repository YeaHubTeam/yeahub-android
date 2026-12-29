package ru.yeahub.home.impl.data.mapper

import ru.yeahub.home.impl.data.remote.dto.ActiveQuizDto
import ru.yeahub.home.impl.data.remote.dto.ActiveTrainingResponse
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel

fun ActiveTrainingResponse.toDomain(): InterviewTrainingModel? {
    val quizzes = data.flatten()

    for (quiz in quizzes) {
        val training = quiz.toDomain()

        if (training != null) {
            return training
        }
    }

    return null
}

private fun ActiveQuizDto.toDomain(): InterviewTrainingModel? {
    val questions = questions.orEmpty()
    val answeredIds = getAnsweredQuestionIds()

    for ((index, question) in questions.withIndex()) {
        if (question.id !in answeredIds) {
            return InterviewTrainingModel(
                questionText = question.title,
                currentQuestionNumber = index + 1,
                totalQuestions = fullCount,
            )
        }
    }

    return null
}

private fun ActiveQuizDto.getAnsweredQuestionIds(): Set<Long> {
    return response?.answers.orEmpty()
        .filter { !it.answer.isNullOrBlank() }
        .map { it.questionId }
        .toSet()
}