package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.dto.InterviewStatsResponse
import ru.yeahub.home.impl.data.remote.dto.QuestionStatsDto
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.test.TestArgumentsProvider

class InterviewStatsMapperTest {
    @ParameterizedTest
    @ArgumentsSource(InterviewStatsMapperArgumentsProvider::class)
    fun `should map statistics with progress between zero and one`(testCase: InterviewStatsMapperTestCase) {
        val result = testCase.dataToTest.toDomain(testCase.progress)

        assertEquals(testCase.expectedResult, result)
    }

    data class InterviewStatsMapperTestCase(
        val dataToTest: InterviewStatsResponse,
        val progress: Double,
        val expectedResult: InterviewStatsModel,
    )

    class InterviewStatsMapperArgumentsProvider : TestArgumentsProvider<InterviewStatsMapperTestCase>() {
        private val stats = InterviewStatsResponse(QuestionStatsDto(100, 10, 15, 75))

        override fun testCases(): List<InterviewStatsMapperTestCase> = listOf(
            InterviewStatsMapperTestCase(stats, 75.0, InterviewStatsModel(0.75f, 100, 10, 15, 75)),
            InterviewStatsMapperTestCase(stats, -10.0, InterviewStatsModel(0f, 100, 10, 15, 75)),
            InterviewStatsMapperTestCase(stats, 150.0, InterviewStatsModel(1f, 100, 10, 15, 75)),
        )
    }
}
