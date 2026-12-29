package ru.yeahub.home.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.home.impl.data.mapper.toDomain
import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.network_api.models.GetCollectionResponse
import ru.yeahub.network_api.models.GetCompanyResponse
import ru.yeahub.network_api.models.NestedSpecializationResponse
import ru.yeahub.network_api.models.NestedUserReferenceDto
import ru.yeahub.test.TestArgumentsProvider

class CollectionMapperTest {
    @ParameterizedTest
    @ArgumentsSource(CollectionMapperArgumentsProvider::class)
    fun `should map collection metadata to domain`(testCase: CollectionMapperTestCase) {
        val result = testCase.dataToTest.toDomain()

        assertEquals(testCase.expectedResult, result)
    }

    data class CollectionMapperTestCase(
        val dataToTest: GetCollectionResponse,
        val expectedResult: CollectionModel,
    )

    class CollectionMapperArgumentsProvider : TestArgumentsProvider<CollectionMapperTestCase>() {
        private val author = NestedUserReferenceDto(id = "user", username = "author")
        private val date = "2024-04-15T10:00:00Z"
        private val dto = GetCollectionResponse(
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

        override fun testCases(): List<CollectionMapperTestCase> = listOf(
            CollectionMapperTestCase(
                dataToTest = dto,
                expectedResult = CollectionModel(
                    imageRes = "https://example.com/image.jpg",
                    tags = listOf("Kotlin", "Compose"),
                    title = "Основы Kotlin",
                    isFree = false,
                    questionsCount = 15,
                    additionalTags = listOf("Mobile", "Android"),
                ),
            ),
            CollectionMapperTestCase(
                dataToTest = dto.copy(
                    imageSrc = null,
                    keywords = null,
                    isFree = true,
                    specializations = emptyList(),
                ),
                expectedResult = CollectionModel(
                    imageRes = null,
                    tags = null,
                    title = "Основы Kotlin",
                    isFree = true,
                    questionsCount = 15,
                    additionalTags = emptyList(),
                ),
            ),
        )
    }
}
