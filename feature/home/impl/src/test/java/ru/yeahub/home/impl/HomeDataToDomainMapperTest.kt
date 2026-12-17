package ru.yeahub.home.impl

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.data.remote.dto.ActiveQuizDto
import ru.yeahub.home.impl.data.remote.dto.ActiveTrainingResponse
import ru.yeahub.home.impl.data.remote.dto.InterviewHistoryItemDto
import ru.yeahub.home.impl.data.remote.dto.InterviewStatsResponse
import ru.yeahub.home.impl.data.remote.dto.QuestionStatsDto
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswerDto
import ru.yeahub.home.impl.data.remote.dto.TrainingAnswersDto
import ru.yeahub.home.impl.data.remote.dto.TrainingQuestionDto
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.network_api.models.GetCollectionResponse
import ru.yeahub.network_api.models.GetCompanyResponse
import ru.yeahub.network_api.models.GetQuestionResponse
import ru.yeahub.network_api.models.NestedSpecializationResponse
import ru.yeahub.network_api.models.NestedUserReferenceDto

class HomeDataToDomainMapperTest {

    private val author = NestedUserReferenceDto(id = "user", username = "author")
    private val date = "2024-04-15T10:00:00Z"
    private val history = InterviewHistoryItemDto(
        startDate = date,
        endDate = "2024-04-16T11:00:00Z",
        quizNumber = 3,
        successCount = null,
        fullCount = null,
    )

    @Test
    fun `should use start date and count only known and unknown answers`() {
        val dto = history.copy(
            response = TrainingAnswersDto(
                answers = listOf(
                    TrainingAnswerDto(1L, "KNOWN"),
                    TrainingAnswerDto(2L, "UNKNOWN"),
                    TrainingAnswerDto(3L, "KNOWN"),
                    TrainingAnswerDto(4L, null),
                    TrainingAnswerDto(5L, "SKIPPED"),
                ),
            ),
        )
        val expected = InterviewHistoryModel(date, 3, 2, 1)

        assertEquals(expected, dto.toDomain())
    }

    @Test
    fun `should keep counts null when answers were not provided`() {
        val actual = history.copy(response = null, quizNumber = null).toDomain()

        assertNull(actual.interviewNumber)
        assertNull(actual.positiveCount)
        assertNull(actual.negativeCount)
    }

    @Test
    fun `should count zero answers for an empty list`() {
        val dto = history.copy(response = TrainingAnswersDto(emptyList()))

        assertEquals(InterviewHistoryModel(date, 3, 0, 0), dto.toDomain())
    }

    @Test
    fun `should map question title rate and complexity`() {
        val dto = questionDto()

        assertEquals(QuestionModel("Что такое Compose?", 4, 7L), dto.toDomain())
    }

    @Test
    fun `should preserve missing rate and complexity`() {
        val dto = questionDto().copy(rate = null, complexity = null)

        assertEquals(QuestionModel("Что такое Compose?", null, null), dto.toDomain())
    }

    @Test
    fun `should map keywords and specialization titles in original order`() {
        val dto = collectionDto()
        val expected = CollectionModel(
            imageRes = "https://example.com/image.jpg",
            tags = listOf("Kotlin", "Compose"),
            title = "Основы Kotlin",
            isFree = false,
            questionsCount = 15,
            additionalTags = listOf("Mobile", "Android"),
        )

        assertEquals(expected, dto.toDomain())
    }

    @Test
    fun `should preserve missing collection metadata and empty specializations`() {
        val dto = collectionDto().copy(
            imageSrc = null,
            keywords = null,
            isFree = true,
            specializations = emptyList(),
        )

        val actual = dto.toDomain()

        assertNull(actual.imageRes)
        assertNull(actual.tags)
        assertTrue(actual.isFree)
        assertEquals(emptyList<String>(), actual.additionalTags)
    }

    @Test
    fun `should select the first unanswered question by id`() {
        val quiz = ActiveQuizDto(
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
        val response = ActiveTrainingResponse(listOf(listOf(quiz)))

        assertEquals(InterviewTrainingModel("Второй", 2, 3), response.toDomain())
    }

    @Test
    fun `should return null when there are no active quizzes`() {
        val response = ActiveTrainingResponse(emptyList())

        assertNull(response.toDomain())
    }

    @Test
    fun `should show first question when answers and total are missing`() {
        val quiz = ActiveQuizDto(
            fullCount = null,
            questions = listOf(TrainingQuestionDto(1L, "Что такое Kotlin?")),
            response = null,
        )
        val response = ActiveTrainingResponse(listOf(listOf(quiz)))

        assertEquals(InterviewTrainingModel("Что такое Kotlin?", 1, null), response.toDomain())
    }

    @Test
    fun `should map statistics and convert progress to a fraction`() {
        val response = InterviewStatsResponse(
            QuestionStatsDto(
                uniqueQuestionsCount = 100,
                unlearnedQuestionsCount = 10,
                inProgressQuestionsCount = 15,
                learnedQuestionsCount = 75,
            ),
        )
        val expected = InterviewStatsModel(0.75f, 100, 10, 15, 75)

        assertEquals(expected, response.toDomain(75.0))
    }

    @Test
    fun `should keep chart progress between zero and one`() {
        val response = InterviewStatsResponse(QuestionStatsDto(100, 10, 15, 75))

        assertEquals(0f, response.toDomain(-10.0).chartPercent, 0f)
        assertEquals(1f, response.toDomain(150.0).chartPercent, 0f)
    }

    private fun questionDto() = GetQuestionResponse(
        id = 1L,
        title = "Что такое Compose?",
        description = "Описание",
        code = null,
        imageSrc = null,
        keywords = null,
        longAnswer = null,
        shortAnswer = null,
        status = null,
        rate = 4,
        complexity = 7L,
        createdById = author.id,
        updatedById = null,
        questionSpecializations = emptyList(),
        questionSkills = emptyList(),
        createdAt = date,
        updatedAt = date,
        createdBy = author,
        updatedBy = null,
    )

    private fun collectionDto() = GetCollectionResponse(
        id = 1,
        title = "Основы Kotlin",
        description = "Описание",
        imageSrc = "https://example.com/image.jpg",
        isFree = false,
        keywords = listOf("Kotlin", "Compose"),
        questionsCount = 15,
        specializations = listOf(
            NestedSpecializationResponse(1L, "Mobile", "", null, date, date),
            NestedSpecializationResponse(2L, "Android", "", null, date, date),
        ),
        company = GetCompanyResponse(
            id = "company",
            title = "Компания",
            legalName = null,
            description = null,
            imageSrc = null,
            inn = null,
            kpp = null,
            createdAt = date,
            updatedAt = date,
        ),
        createdBy = author,
        createdAt = date,
        updatedAt = date,
    )
}
