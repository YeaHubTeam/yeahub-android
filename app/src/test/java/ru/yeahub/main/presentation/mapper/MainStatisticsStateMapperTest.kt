package ru.yeahub.main.presentation.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainInterviewStatisticsModel
import ru.yeahub.main.presentation.state.CollectionsData
import ru.yeahub.main.presentation.state.MainPersonalData
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.state.QuestionsData
import ru.yeahub.main.presentation.state.StatisticsData
import ru.yeahub.test.TestArgumentsProvider

class MainStatisticsStateMapperTest {

    @ParameterizedTest
    @ArgumentsSource(StatisticsStateArgumentsProvider::class)
    fun `should map statistics to section state with a whole percentage`(testCase: StatisticsStateTestCase) {
        val result = MainScreenMapper().getScreenState(
            questions = QuestionsData(SectionStatus.LOADING, emptyList()),
            collections = CollectionsData(SectionStatus.LOADING, emptyList()),
            personal = MainPersonalData(
                profile = null,
                trainer = null,
                statistics = StatisticsData(SectionStatus.CONTENT, testCase.dataToTest),
                history = null,
            ),
            isRefreshing = false,
        ).statistics
        assertEquals(testCase.expectedResult, result)
    }

    data class StatisticsStateTestCase(
        val dataToTest: MainInterviewStatisticsModel,
        val expectedResult: MainScreenState.Content.Statistics,
    )

    class StatisticsStateArgumentsProvider : TestArgumentsProvider<StatisticsStateTestCase>() {

        private val model = MainInterviewStatisticsModel(
            progress = 50.5,
            total = 25,
            new = 3,
            inProgress = 13,
            learned = 9,
        )
        private val content = MainScreenState.Content.Statistics(
            status = SectionStatus.CONTENT,
            progress = 51,
            total = 25,
            new = 3,
            inProgress = 13,
            learned = 9,
        )

        override fun testCases(): List<StatisticsStateTestCase> =
            listOf(
                StatisticsStateTestCase(
                    dataToTest = MainInterviewStatisticsModel(0.0, 0, 0, 0, 0),
                    expectedResult = MainScreenState.Content.Statistics(SectionStatus.EMPTY, 0, 0, 0, 0, 0),
                ),
                StatisticsStateTestCase(
                    dataToTest = model.copy(progress = Double.NaN),
                    expectedResult = content.copy(status = SectionStatus.ERROR, progress = 0),
                ),
                StatisticsStateTestCase(model, content),
                StatisticsStateTestCase(model.copy(progress = 0.0), content.copy(progress = 0)),
                StatisticsStateTestCase(model.copy(progress = -1.0), content.copy(progress = 0)),
                StatisticsStateTestCase(model.copy(progress = 101.0), content.copy(progress = 100)),
            )
    }
}
