package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainQuestionModel
import ru.yeahub.network_api.models.GetPublicQuestionsResponse
import ru.yeahub.network_api.models.GetQuestionResponse
import ru.yeahub.network_api.models.NestedUserReferenceDto
import ru.yeahub.test.TestArgumentsProvider

class MainQuestionDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainQuestionDataToDomainMapperArgumentsProvider::class)
    fun `should map questions response to domain models`(
        testCase: MainQuestionDataToDomainMapperTestCase,
    ) {
        val result = MainQuestionDataToDomainMapper().mapList(
            testCase.dataToTest,
        )

        assertEquals(testCase.expectedResult, result)
    }

    data class MainQuestionDataToDomainMapperTestCase(
        val dataToTest: GetPublicQuestionsResponse,
        val expectedResult: List<MainQuestionModel>,
    )

    class MainQuestionDataToDomainMapperArgumentsProvider :
        TestArgumentsProvider<MainQuestionDataToDomainMapperTestCase>() {

        private val question = GetQuestionResponse(
            id = 1L,
            title = "Что такое Virtual DOM?",
            description = "Описание вопроса",
            code = null,
            imageSrc = null,
            keywords = null,
            longAnswer = null,
            shortAnswer = null,
            status = "public",
            rate = 4,
            complexity = 10L,
            createdById = "user_1",
            updatedById = null,
            questionSpecializations = emptyList(),
            questionSkills = emptyList(),
            createdAt = "2026-01-01",
            updatedAt = "2026-01-01",
            createdBy = NestedUserReferenceDto(
                id = "user_1",
                username = "User",
            ),
            updatedBy = null,
        )

        override fun testCases(): List<MainQuestionDataToDomainMapperTestCase> =
            listOf(
                MainQuestionDataToDomainMapperTestCase(
                    dataToTest = GetPublicQuestionsResponse(
                        page = 1L,
                        limit = 3L,
                        total = 2L,
                        data = listOf(
                            question,
                            question.copy(
                                id = 2L,
                                title = "Что такое Kotlin?",
                                rate = 5,
                                complexity = 7L,
                            ),
                        ),
                    ),
                    expectedResult = listOf(
                        MainQuestionModel(
                            id = 1L,
                            title = "Что такое Virtual DOM?",
                            rate = 4,
                            complexity = 10L,
                        ),
                        MainQuestionModel(
                            id = 2L,
                            title = "Что такое Kotlin?",
                            rate = 5,
                            complexity = 7L,
                        ),
                    ),
                ),
                MainQuestionDataToDomainMapperTestCase(
                    dataToTest = GetPublicQuestionsResponse(
                        page = 1L,
                        limit = 3L,
                        total = 0L,
                        data = emptyList(),
                    ),
                    expectedResult = emptyList(),
                ),
                MainQuestionDataToDomainMapperTestCase(
                    dataToTest = GetPublicQuestionsResponse(
                        page = 1L,
                        limit = 3L,
                        total = 1L,
                        data = listOf(
                            question.copy(
                                rate = null,
                                complexity = null,
                            ),
                        ),
                    ),
                    expectedResult = listOf(
                        MainQuestionModel(
                            id = 1L,
                            title = "Что такое Virtual DOM?",
                            rate = null,
                            complexity = null,
                        ),
                    ),
                ),
            )
    }
}