package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.network_api.models.GetActiveQuizzesResponse
import ru.yeahub.network_api.models.GetActiveQuizzesResponse.Answer
import ru.yeahub.network_api.models.GetActiveQuizzesResponse.Question
import ru.yeahub.network_api.models.GetActiveQuizzesResponse.Quiz
import ru.yeahub.network_api.models.GetActiveQuizzesResponse.Response
import ru.yeahub.test.TestArgumentsProvider

class MainTrainerDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(TrainerArgumentsProvider::class)
    fun `should select the first unanswered question in quiz order`(testCase: TrainerTestCase) {
        val result = MainTrainerDataToDomainMapper().map(GetActiveQuizzesResponse(testCase.quizzes))
        assertEquals(testCase.expectedResult, result)
    }

    data class TrainerTestCase(
        val quizzes: List<Quiz>,
        val expectedResult: MainTrainerModel?,
    )

    class TrainerArgumentsProvider : TestArgumentsProvider<TrainerTestCase>() {

        private val quiz = Quiz(
            id = "quiz",
            fullCount = 3,
            questions = listOf(Question(12, "First"), Question(7, "Second"), Question(9, "Third")),
            response = null,
        )
        private val first = Answer(12, "First", "UNKNOWN")
        private val second = Answer(7, "Second", null)
        private val third = Answer(9, "Third", "REPEAT")

        private val completed = Response(listOf(first, second.copy(answer = "KNOWN"), third))

        override fun testCases(): List<TrainerTestCase> =
            listOf(
                TrainerTestCase(emptyList(), null),
                TrainerTestCase(
                    quizzes = listOf(quiz.copy(fullCount = null)),
                    expectedResult = MainTrainerModel("quiz", "First", 1, 3),
                ),
                TrainerTestCase(
                    quizzes = listOf(quiz.copy(response = Response(listOf(third, first, second)))),
                    expectedResult = MainTrainerModel("quiz", "Second", 2, 3),
                ),
                TrainerTestCase(
                    quizzes = listOf(quiz.copy(questions = null, response = Response(listOf(first, second)))),
                    expectedResult = MainTrainerModel("quiz", "Second", 2, 3),
                ),
                TrainerTestCase(
                    quizzes = listOf(quiz.copy(response = completed)),
                    expectedResult = null,
                ),
                TrainerTestCase(listOf(quiz.copy(questions = emptyList(), fullCount = 0)), null),
            )
    }
}
