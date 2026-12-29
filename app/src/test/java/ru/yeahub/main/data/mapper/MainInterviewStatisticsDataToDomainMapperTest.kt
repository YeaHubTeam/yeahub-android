package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.network_api.models.GetProfileStatisticResponse
import ru.yeahub.test.TestArgumentsProvider

class MainInterviewStatisticsDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(StatisticsArgumentsProvider::class)
    fun `should combine question counts with server progress`(testCase: StatisticsTestCase) {
        val result = MainInterviewStatisticsDataToDomainMapper().map(testCase.dataToTest, testCase.progress)
        assertEquals(testCase.expectedResult, result)
    }

    data class StatisticsTestCase(
        val dataToTest: GetProfileStatisticResponse,
        val progress: Double,
        val expectedResult: MainInterviewStatisticsModel,
    )

    class StatisticsArgumentsProvider : TestArgumentsProvider<StatisticsTestCase>() {

        override fun testCases(): List<StatisticsTestCase> =
            listOf(
                StatisticsTestCase(
                    dataToTest = GetProfileStatisticResponse(
                        questionsStat = GetProfileStatisticResponse.QuestionStat(
                            uniqueQuestionsCount = 25,
                            learnedQuestionsCount = 9,
                            inProgressQuestionsCount = 13,
                            unlearnedQuestionsCount = 3,
                        ),
                    ),
                    progress = 50.5,
                    expectedResult = MainInterviewStatisticsModel(
                        progress = 50.5,
                        total = 25,
                        new = 3,
                        inProgress = 13,
                        learned = 9,
                    ),
                ),
                StatisticsTestCase(
                    dataToTest = GetProfileStatisticResponse(GetProfileStatisticResponse.QuestionStat(0, 0, 0, 0)),
                    progress = 0.0,
                    expectedResult = MainInterviewStatisticsModel(0.0, 0, 0, 0, 0),
                ),
            )
    }
}
