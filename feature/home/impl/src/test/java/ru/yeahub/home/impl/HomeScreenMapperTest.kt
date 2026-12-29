package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.presentation.mapper.HomeScreenMapper
import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel
import ru.yeahub.home.impl.presentation.state.HomeScreenState
import ru.yeahub.home.impl.presentation.state.SectionState
import ru.yeahub.test.TestArgumentsProvider
import ru.yeahub.ui.R as CoreUiR

class HomeScreenMapperTest {
    @ParameterizedTest(name = "{0}")
    @ArgumentsSource(HomeScreenMapperArgumentsProvider::class)
    fun `should map each section independently`(testCase: HomeScreenMapperTestCase) {
        val result = HomeScreenMapper().getScreenState(
            training = testCase.training,
            interviewStats = testCase.interviewStats,
            questions = testCase.questions,
            interviewHistory = testCase.interviewHistory,
            collections = testCase.collections,
        )

        assertEquals(testCase.expectedResult, result)
        val collections = result.collections
        if (collections is SectionState.Content) {
            assertEquals(testCase.expectedLabels, collections.data.map { it.accessLabel })
        }
    }

    data class HomeScreenMapperTestCase(
        val name: String,
        val training: SectionState<InterviewTrainingModel>,
        val interviewStats: SectionState<InterviewStatsModel>,
        val questions: SectionState<List<QuestionModel>>,
        val interviewHistory: SectionState<List<InterviewHistoryModel>>,
        val collections: SectionState<List<CollectionModel>>,
        val expectedResult: HomeScreenState,
        val expectedLabels: List<String>,
    ) {
        override fun toString(): String = name
    }

    class HomeScreenMapperArgumentsProvider : TestArgumentsProvider<HomeScreenMapperTestCase>() {
        private val loading = HomeScreenMapperTestCase(
            name = "All sections loading",
            training = SectionState.Loading,
            interviewStats = SectionState.Loading,
            questions = SectionState.Loading,
            interviewHistory = SectionState.Loading,
            collections = SectionState.Loading,
            expectedResult = HomeScreenState.Loading,
            expectedLabels = emptyList(),
        )

        private val freeCollection = CollectionModel(
            imageRes = "https://example.com/image.jpg",
            tags = listOf("Android", "Kotlin"),
            title = "Основы Kotlin",
            isFree = true,
            questionsCount = 15,
            additionalTags = listOf("Mobile"),
        )

        private val freeCollectionUi = CollectionUiModel(
            imageRes = CoreUiR.drawable.product_image,
            imageUrl = "https://example.com/image.jpg",
            tags = listOf("Android", "Kotlin"),
            title = "Основы Kotlin",
            isForParticipants = false,
            questionsCount = 15,
            additionalTags = listOf("Mobile"),
        )

        override fun testCases(): List<HomeScreenMapperTestCase> = listOf(
            loading,
            loading.copy(
                name = "Free collection with image and tags",
                collections = SectionState.Content(listOf(freeCollection)),
                expectedResult = HomeScreenState.Loading.copy(
                    collections = SectionState.Content(listOf(freeCollectionUi)),
                ),
                expectedLabels = listOf("Для всех"),
            ),
            loading.copy(
                name = "Paid collection without image or tags",
                collections = SectionState.Content(
                    listOf(
                        freeCollection.copy(imageRes = null, tags = null, isFree = false, additionalTags = null),
                    ),
                ),
                expectedResult = HomeScreenState.Loading.copy(
                    collections = SectionState.Content(
                        listOf(
                            freeCollectionUi.copy(
                                imageUrl = null,
                                tags = emptyList(),
                                isForParticipants = true,
                                additionalTags = emptyList(),
                            ),
                        ),
                    ),
                ),
                expectedLabels = listOf("Для участников"),
            ),
            loading.copy(
                name = "History with timestamp",
                interviewHistory = SectionState.Content(
                    listOf(InterviewHistoryModel("2024-04-15T10:30:00Z", 3, 10, 5)),
                ),
                expectedResult = HomeScreenState.Loading.copy(
                    interviewHistory = SectionState.Content(listOf(InterviewHistoryUiModel("15/04/2024", "3", 10, 5))),
                ),
            ),
            loading.copy(
                name = "History with date only",
                interviewHistory = SectionState.Content(listOf(InterviewHistoryModel("2024-12-01", 1, 0, 0))),
                expectedResult = HomeScreenState.Loading.copy(
                    interviewHistory = SectionState.Content(listOf(InterviewHistoryUiModel("01/12/2024", "1", 0, 0))),
                ),
            ),
            loading.copy(
                name = "History with invalid date and missing details",
                interviewHistory = SectionState.Content(
                    listOf(InterviewHistoryModel("invalid-date", null, null, null)),
                ),
                expectedResult = HomeScreenState.Loading.copy(
                    interviewHistory = SectionState.Content(
                        listOf(InterviewHistoryUiModel("invalid-date", null, null, null)),
                    ),
                ),
            ),
            loading.copy(
                name = "Statistics with progress",
                interviewStats = SectionState.Content(InterviewStatsModel(0.75f, 20, 2, 3, 15)),
                expectedResult = HomeScreenState.Loading.copy(
                    interviewStats = SectionState.Content(InterviewStatsUiModel(0.75f, 20, 2, 3, 15)),
                ),
            ),
            loading.copy(
                name = "Training with total",
                training = SectionState.Content(InterviewTrainingModel("Что такое Kotlin?", 3, 10)),
                expectedResult = HomeScreenState.Loading.copy(
                    training = SectionState.Content(InterviewTrainingUiModel("Что такое Kotlin?", 3, 10)),
                ),
            ),
            loading.copy(
                name = "Training without total",
                training = SectionState.Content(InterviewTrainingModel("Что такое Kotlin?", 3, null)),
                expectedResult = HomeScreenState.Loading.copy(
                    training = SectionState.Content(InterviewTrainingUiModel("Что такое Kotlin?", 3, null)),
                ),
            ),
            loading.copy(
                name = "Question with rating and complexity",
                questions = SectionState.Content(listOf(QuestionModel("Что такое Compose?", 4, 7L))),
                expectedResult = HomeScreenState.Loading.copy(
                    questions = SectionState.Content(listOf(QuestionUiModel("Что такое Compose?", 4, 7L))),
                ),
            ),
            loading.copy(
                name = "Question without rating or complexity",
                questions = SectionState.Content(listOf(QuestionModel("Что такое Compose?", null, null))),
                expectedResult = HomeScreenState.Loading.copy(
                    questions = SectionState.Content(listOf(QuestionUiModel("Что такое Compose?", null, null))),
                ),
            ),
            loading.copy(
                name = "Content, loading and error on the same screen",
                training = SectionState.Content(InterviewTrainingModel("Kotlin", 2, null)),
                questions = SectionState.Content(listOf(QuestionModel("Compose", 4, 7L))),
                interviewHistory = SectionState.Error,
                collections = SectionState.Content(emptyList()),
                expectedResult = HomeScreenState(
                    training = SectionState.Content(InterviewTrainingUiModel("Kotlin", 2, null)),
                    interviewStats = SectionState.Loading,
                    questions = SectionState.Content(listOf(QuestionUiModel("Compose", 4, 7L))),
                    interviewHistory = SectionState.Error,
                    collections = SectionState.Content(emptyList()),
                ),
            ),
        )
    }
}
