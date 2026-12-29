package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.network_api.models.GetQuizzesHistoryResponse
import ru.yeahub.test.TestArgumentsProvider

class MainInterviewDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainInterviewDataToDomainMapperArgumentsProvider::class)
    fun `should map interview history preserving order and missing results`(
        testCase: MainInterviewDataToDomainMapperTestCase,
    ) {
        val result = MainInterviewDataToDomainMapper().mapList(testCase.dataToTest)
        assertEquals(testCase.expectedResult, result)
    }

    data class MainInterviewDataToDomainMapperTestCase(
        val dataToTest: GetQuizzesHistoryResponse,
        val expectedResult: List<MainInterviewModel>,
    )

    class MainInterviewDataToDomainMapperArgumentsProvider :
        TestArgumentsProvider<MainInterviewDataToDomainMapperTestCase>() {

        private val dto = GetQuizzesHistoryResponse.Quiz(
            id = "quiz-2",
            startDate = "2024-06-19T18:25:43.511Z",
            quizNumber = 15,
            fullCount = 60,
            successCount = 45,
        )

        private val model = MainInterviewModel(
            id = "quiz-2",
            startDate = "2024-06-19T18:25:43.511Z",
            number = 15,
            correctAnswers = 45,
            incorrectAnswers = 15,
        )

        override fun testCases(): List<MainInterviewDataToDomainMapperTestCase> =
            listOf(
                MainInterviewDataToDomainMapperTestCase(
                    dataToTest = GetQuizzesHistoryResponse(
                        listOf(dto, dto.copy(id = "quiz-1", quizNumber = 8, successCount = 0)),
                    ),
                    expectedResult = listOf(
                        model,
                        model.copy(id = "quiz-1", number = 8, correctAnswers = 0, incorrectAnswers = 60),
                    ),
                ),
                MainInterviewDataToDomainMapperTestCase(
                    dataToTest = GetQuizzesHistoryResponse(emptyList()),
                    expectedResult = emptyList(),
                ),
                MainInterviewDataToDomainMapperTestCase(
                    dataToTest = GetQuizzesHistoryResponse(listOf(dto.copy(quizNumber = null, successCount = null))),
                    expectedResult = listOf(model.copy(number = null, correctAnswers = null, incorrectAnswers = null)),
                ),
                MainInterviewDataToDomainMapperTestCase(
                    dataToTest = GetQuizzesHistoryResponse(listOf(dto.copy(fullCount = null))),
                    expectedResult = listOf(model.copy(incorrectAnswers = null)),
                ),
                MainInterviewDataToDomainMapperTestCase(
                    dataToTest = GetQuizzesHistoryResponse(listOf(dto.copy(successCount = 70))),
                    expectedResult = listOf(model.copy(correctAnswers = null, incorrectAnswers = null)),
                ),
            )
    }
}
