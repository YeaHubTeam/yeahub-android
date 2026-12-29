package ru.yeahub.main.presentation.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainInterviewModel
import ru.yeahub.main.presentation.state.CollectionsData
import ru.yeahub.main.presentation.state.HistoryData
import ru.yeahub.main.presentation.state.MainPersonalData
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.state.QuestionsData
import ru.yeahub.test.TestArgumentsProvider

class MainHistoryStateMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainHistoryStateMapperArgumentsProvider::class)
    fun `should map history to section state with formatted dates`(testCase: MainHistoryStateMapperTestCase) {
        val result = MainScreenMapper().getScreenState(
            questions = QuestionsData(SectionStatus.LOADING, emptyList()),
            collections = CollectionsData(SectionStatus.LOADING, emptyList()),
            personal = MainPersonalData(
                profile = null,
                trainer = null,
                statistics = null,
                history = HistoryData(SectionStatus.CONTENT, testCase.dataToTest),
            ),
            isRefreshing = false,
        ).history
        assertEquals(testCase.expectedResult, result)
    }

    data class MainHistoryStateMapperTestCase(
        val dataToTest: List<MainInterviewModel>,
        val expectedResult: MainScreenState.Content.History,
    )

    class MainHistoryStateMapperArgumentsProvider :
        TestArgumentsProvider<MainHistoryStateMapperTestCase>() {

        private val model = MainInterviewModel(
            id = "quiz",
            startDate = "2024-02-29T23:45:00.000Z",
            number = 7,
            correctAnswers = 5,
            incorrectAnswers = 2,
        )
        private val item = MainScreenState.Content.HistoryItem(
            id = "quiz",
            date = "29/02/2024",
            number = 7,
            correctAnswers = 5,
            incorrectAnswers = 2,
        )

        override fun testCases(): List<MainHistoryStateMapperTestCase> =
            listOf(
                MainHistoryStateMapperTestCase(
                    dataToTest = emptyList(),
                    expectedResult = MainScreenState.Content.History(SectionStatus.EMPTY, emptyList()),
                ),
                MainHistoryStateMapperTestCase(
                    dataToTest = listOf(model),
                    expectedResult = MainScreenState.Content.History(SectionStatus.CONTENT, listOf(item)),
                ),
                MainHistoryStateMapperTestCase(
                    dataToTest = listOf(model.copy(startDate = "2025-02-29T00:00:00Z")),
                    expectedResult = MainScreenState.Content.History(
                        status = SectionStatus.CONTENT,
                        items = listOf(item.copy(date = null)),
                    ),
                ),
            )
    }
}
