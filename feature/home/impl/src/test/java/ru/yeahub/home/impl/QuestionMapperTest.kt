package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.network_api.models.GetQuestionResponse
import ru.yeahub.network_api.models.NestedUserReferenceDto
import ru.yeahub.test.TestArgumentsProvider

class QuestionMapperTest {
    @ParameterizedTest
    @ArgumentsSource(QuestionMapperArgumentsProvider::class)
    fun `should map question metadata to domain`(testCase: QuestionMapperTestCase) {
        val result = testCase.dataToTest.toDomain()

        assertEquals(testCase.expectedResult, result)
    }

    data class QuestionMapperTestCase(
        val dataToTest: GetQuestionResponse,
        val expectedResult: QuestionModel,
    )

    class QuestionMapperArgumentsProvider : TestArgumentsProvider<QuestionMapperTestCase>() {
        private val author = NestedUserReferenceDto(id = "user", username = "author")
        private val date = "2024-04-15T10:00:00Z"
        private val dto = GetQuestionResponse(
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

        override fun testCases(): List<QuestionMapperTestCase> = listOf(
            QuestionMapperTestCase(dto, QuestionModel("Что такое Compose?", 4, 7L)),
            QuestionMapperTestCase(
                dataToTest = dto.copy(rate = null, complexity = null),
                expectedResult = QuestionModel("Что такое Compose?", null, null),
            ),
        )
    }
}
