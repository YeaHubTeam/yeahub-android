package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.dto.ActiveQuizDto
import ru.yeahub.home.impl.data.remote.dto.ActiveTrainingResponse
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswerDto
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswersDto
import ru.yeahub.home.impl.data.remote.dto.TrainingQuestionDto
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.test.TestArgumentsProvider

class ActiveTrainingMapperTest {
    @ParameterizedTest
    @ArgumentsSource(ActiveTrainingMapperArgumentsProvider::class)
    fun `should find the first unanswered question or return null`(testCase: ActiveTrainingMapperTestCase) {
        val result = testCase.dataToTest.toDomain()

        assertEquals(testCase.expectedResult, result)
    }

    data class ActiveTrainingMapperTestCase(
        val dataToTest: ActiveTrainingResponse,
        val expectedResult: InterviewTrainingModel?,
    )

    class ActiveTrainingMapperArgumentsProvider : TestArgumentsProvider<ActiveTrainingMapperTestCase>() {
        private val quiz = ActiveQuizDto(
            fullCount = 3,
            questions = listOf(
                TrainingQuestionDto(10L, "Первый"),
                TrainingQuestionDto(20L, "Второй"),
                TrainingQuestionDto(30L, "Третий"),
            ),
            response = TrainingAnswersDto(
                answers = listOf(
                    TrainingAnswerDto(10L, "UNKNOWN"),
                    TrainingAnswerDto(30L, "KNOWN"),
                ),
            ),
        )

        private val quizWithoutAnswers = ActiveQuizDto(
            fullCount = null,
            questions = listOf(TrainingQuestionDto(1L, "Что такое Kotlin?")),
            response = null,
        )

        override fun testCases(): List<ActiveTrainingMapperTestCase> = listOf(
            ActiveTrainingMapperTestCase(
                dataToTest = ActiveTrainingResponse(listOf(listOf(quiz))),
                expectedResult = InterviewTrainingModel("Второй", 2, 3),
            ),
            ActiveTrainingMapperTestCase(ActiveTrainingResponse(emptyList()), null),
            ActiveTrainingMapperTestCase(
                dataToTest = ActiveTrainingResponse(listOf(listOf(quizWithoutAnswers))),
                expectedResult = InterviewTrainingModel("Что такое Kotlin?", 1, null),
            ),
        )
    }
}
