package ru.yeahub.main.data.mapper

import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.network_api.models.GetActiveQuizzesResponse

class MainTrainerDataToDomainMapper {

    fun map(dto: GetActiveQuizzesResponse): MainTrainerModel? =
        dto.data.firstNotNullOfOrNull { quiz -> currentQuestion(quiz) }

    private fun currentQuestion(quiz: GetActiveQuizzesResponse.Quiz): MainTrainerModel? {
        val answers = quiz.response?.answers.orEmpty()
        val answeredIds = answers.filter { !it.answer.isNullOrBlank() }.map { it.questionId }.toSet()
        val questions = quiz.questions.orEmpty().ifEmpty {
            answers.map { GetActiveQuizzesResponse.Question(it.questionId, it.questionTitle.orEmpty()) }
        }
        val index = questions.indexOfFirst { it.id !in answeredIds }
        val title = questions.getOrNull(index)?.title?.takeIf { it.isNotBlank() } ?: return null

        return MainTrainerModel(
            quizId = quiz.id,
            question = title,
            currentQuestion = index + 1,
            questionsCount = maxOf(questions.size, quiz.fullCount ?: 0),
        )
    }
}
