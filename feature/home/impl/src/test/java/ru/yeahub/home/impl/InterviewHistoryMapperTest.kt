package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.dto.InterviewHistoryItemDto
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswerDto
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswersDto
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.test.TestArgumentsProvider

class InterviewHistoryMapperTest {
    @ParameterizedTest
    @ArgumentsSource(InterviewHistoryMapperArgumentsProvider::class)
    fun `should map start date and answer counts`(testCase: InterviewHistoryMapperTestCase) {
        val result = testCase.dataToTest.toDomain()

        assertEquals(testCase.expectedResult, result)
    }

    data class InterviewHistoryMapperTestCase(
        val dataToTest: InterviewHistoryItemDto,
        val expectedResult: InterviewHistoryModel,
    )

    class InterviewHistoryMapperArgumentsProvider : TestArgumentsProvider<InterviewHistoryMapperTestCase>() {
        private val date = "2024-04-15T10:00:00Z"
        private val history = InterviewHistoryItemDto(
            startDate = date,
            endDate = "2024-04-16T11:00:00Z",
            quizNumber = 3,
            successCount = null,
            fullCount = null,
        )

        override fun testCases(): List<InterviewHistoryMapperTestCase> = listOf(
            InterviewHistoryMapperTestCase(
                dataToTest = history.copy(
                    response = TrainingAnswersDto(
                        answers = listOf(
                            TrainingAnswerDto(1L, "KNOWN"),
                            TrainingAnswerDto(2L, "UNKNOWN"),
                            TrainingAnswerDto(3L, "KNOWN"),
                            TrainingAnswerDto(4L, null),
                            TrainingAnswerDto(5L, "SKIPPED"),
                        ),
                    ),
                ),
                expectedResult = InterviewHistoryModel(date, 3, 2, 1),
            ),
            InterviewHistoryMapperTestCase(
                dataToTest = history.copy(response = null, quizNumber = null),
                expectedResult = InterviewHistoryModel(date, null, null, null),
            ),
            InterviewHistoryMapperTestCase(
                dataToTest = history.copy(response = TrainingAnswersDto(emptyList())),
                expectedResult = InterviewHistoryModel(date, 3, 0, 0),
            ),
        )
    }
}
