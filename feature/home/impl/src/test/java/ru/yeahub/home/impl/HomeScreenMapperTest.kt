package ru.yeahub.home.impl

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.presentation.mapper.toUiModel
import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel
import ru.yeahub.ui.R as CoreUiR

class HomeScreenMapperTest {

    @Test
    fun `should map free collection to UI model`() {
        val collection = CollectionModel(
            imageRes = "https://example.com/image.jpg",
            tags = listOf("Android", "Kotlin"),
            title = "Основы Kotlin",
            isFree = true,
            questionsCount = 15,
            additionalTags = listOf("Mobile"),
        )

        val expected = CollectionUiModel(
            imageRes = CoreUiR.drawable.product_image,
            imageUrl = "https://example.com/image.jpg",
            tags = listOf("Android", "Kotlin"),
            title = "Основы Kotlin",
            isForParticipants = false,
            questionsCount = 15,
            additionalTags = listOf("Mobile"),
        )

        val actual = collection.toUiModel()

        assertEquals(expected, actual)
        assertEquals("Для всех", actual.accessLabel)
    }

    @Test
    fun `should map paid collection with nullable fields`() {
        val collection = CollectionModel(
            imageRes = null,
            tags = null,
            title = "Основы Kotlin",
            isFree = false,
            questionsCount = 15,
            additionalTags = null,
        )

        val actual = collection.toUiModel()

        assertTrue(actual.isForParticipants)
        assertEquals("Для участников", actual.accessLabel)
        assertTrue(actual.tags.isEmpty())
        assertTrue(actual.additionalTags.isEmpty())
        assertNull(actual.imageUrl)
    }

    @Test
    fun `should format interview start date and number`() {
        val history = InterviewHistoryModel("2024-04-15T10:30:00Z", 3, 10, 5)
        val expected = InterviewHistoryUiModel("15/04/2024", "3", 10, 5)

        assertEquals(expected, history.toUiModel())
    }

    @Test
    fun `should format interview date without time`() {
        val history = InterviewHistoryModel("2024-12-01", 1, 0, 0)

        assertEquals("01/12/2024", history.toUiModel().interviewDate)
    }

    @Test
    fun `should preserve unrecognized date and missing interview details`() {
        val history = InterviewHistoryModel("invalid-date", null, null, null)
        val expected = InterviewHistoryUiModel("invalid-date", null, null, null)

        assertEquals(expected, history.toUiModel())
    }

    @Test
    fun `should preserve progress and all interview statistics`() {
        val stats = InterviewStatsModel(
            chartPercent = 0.75f,
            total = 20,
            new = 2,
            inProcess = 3,
            studied = 15,
        )
        val expected = InterviewStatsUiModel(
            chartPercent = 0.75f,
            total = 20,
            new = 2,
            inProcess = 3,
            studied = 15,
        )

        assertEquals(expected, stats.toUiModel())
    }

    @Test
    fun `should map training question and progress`() {
        val training = InterviewTrainingModel("Что такое Kotlin?", 3, 10)
        val expected = InterviewTrainingUiModel("Что такое Kotlin?", 3, 10)

        assertEquals(expected, training.toUiModel())
    }

    @Test
    fun `should keep current question when training total is missing`() {
        val training = InterviewTrainingModel("Что такое Kotlin?", 3, null)

        val actual = training.toUiModel()

        assertEquals(3, actual.currentQuestionNumber)
        assertNull(actual.totalQuestions)
    }

    @Test
    fun `should map question with rating and complexity`() {
        val question = QuestionModel("Что такое Compose?", 4, 7L)
        val expected = QuestionUiModel("Что такое Compose?", 4, 7L)

        assertEquals(expected, question.toUiModel())
    }

    @Test
    fun `should preserve missing question rating and complexity`() {
        val question = QuestionModel("Что такое Compose?", null, null)

        val actual = question.toUiModel()

        assertNull(actual.rating)
        assertNull(actual.complexity)
    }
}
