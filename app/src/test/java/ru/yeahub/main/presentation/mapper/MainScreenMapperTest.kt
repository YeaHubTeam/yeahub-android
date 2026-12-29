package ru.yeahub.main.presentation.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.main.presentation.state.CollectionsData
import ru.yeahub.main.presentation.state.HistoryData
import ru.yeahub.main.presentation.state.MainPersonalData
import ru.yeahub.main.presentation.state.MainScreenState.Content
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.state.QuestionsData
import ru.yeahub.main.presentation.state.StatisticsData
import ru.yeahub.test.TestArgumentsProvider

internal class MainScreenMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainScreenMapperArgumentsProvider::class)
    fun `should keep other sections independent of questions result`(testCase: MainScreenMapperTestCase) {
        val collection = MainCollectionModel(1, "Kotlin", null, emptyList(), emptyList(), 3, true)
        val result = MainScreenMapper().getScreenState(
            questions = testCase.dataToTest,
            collections = CollectionsData(SectionStatus.CONTENT, listOf(collection)),
            personal = MainPersonalData(
                profile = null,
                trainer = null,
                statistics = StatisticsData(SectionStatus.LOADING, null),
                history = HistoryData(SectionStatus.ERROR, emptyList()),
            ),
            isRefreshing = true,
        )

        assertEquals(testCase.expectedResult, result.questions)
        assertEquals(SectionStatus.CONTENT, result.collections.status)
        assertEquals(collection.title, result.collections.items.single().title)
        assertNull(result.trainer)
        assertEquals(SectionStatus.LOADING, result.statistics?.status)
        assertEquals(SectionStatus.ERROR, result.history?.status)
        assertEquals(true, result.isRefreshing)
    }

    data class MainScreenMapperTestCase(
        val dataToTest: QuestionsData,
        val expectedResult: Content.Questions,
    )

    class MainScreenMapperArgumentsProvider : TestArgumentsProvider<MainScreenMapperTestCase>() {

        override fun testCases(): List<MainScreenMapperTestCase> =
            listOf(
                MainScreenMapperTestCase(
                    QuestionsData(SectionStatus.LOADING, emptyList()),
                    Content.Questions(SectionStatus.LOADING, emptyList()),
                ),
                MainScreenMapperTestCase(
                    QuestionsData(SectionStatus.ERROR, emptyList()),
                    Content.Questions(SectionStatus.ERROR, emptyList()),
                ),
                MainScreenMapperTestCase(
                    QuestionsData(SectionStatus.CONTENT, emptyList()),
                    Content.Questions(SectionStatus.EMPTY, emptyList()),
                ),
                MainScreenMapperTestCase(
                    QuestionsData(SectionStatus.CONTENT, listOf(MainQuestionModel(1L, "Title", 3, 4L))),
                    Content.Questions(SectionStatus.CONTENT, listOf(Content.Question(1L, "Title", 3, 4L))),
                ),
            )
    }
}
