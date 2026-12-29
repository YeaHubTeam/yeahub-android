package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainCollectionModel
import ru.yeahub.network_api.models.GetCollectionResponse
import ru.yeahub.network_api.models.GetCollectionsResponse
import ru.yeahub.network_api.models.GetCompanyResponse
import ru.yeahub.network_api.models.NestedSpecializationResponse
import ru.yeahub.network_api.models.NestedUserReferenceDto
import ru.yeahub.test.TestArgumentsProvider

class MainCollectionDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainCollectionDataToDomainMapperArgumentsProvider::class)
    fun `should map collections response to domain models`(
        testCase: MainCollectionDataToDomainMapperTestCase,
    ) {
        val result = MainCollectionDataToDomainMapper().mapList(testCase.dataToTest)

        assertEquals(testCase.expectedResult, result)
    }

    data class MainCollectionDataToDomainMapperTestCase(
        val dataToTest: GetCollectionsResponse,
        val expectedResult: List<MainCollectionModel>,
    )

    class MainCollectionDataToDomainMapperArgumentsProvider :
        TestArgumentsProvider<MainCollectionDataToDomainMapperTestCase>() {

        private val dto = GetCollectionResponse(
            id = 1,
            title = "Android",
            description = "",
            imageSrc = "https://example.com/android.png",
            isFree = true,
            keywords = listOf("Kotlin"),
            questionsCount = 12,
            specializations = listOf(
                NestedSpecializationResponse(
                    id = 1L,
                    title = "Mobile",
                    description = "",
                    imageSrc = null,
                    createdAt = "",
                    updatedAt = "",
                ),
            ),
            company = GetCompanyResponse(
                id = "company",
                title = "Company",
                legalName = null,
                description = null,
                imageSrc = null,
                inn = null,
                kpp = null,
                createdAt = "",
                updatedAt = "",
            ),
            createdBy = NestedUserReferenceDto(id = "user", username = "Name"),
            createdAt = "",
            updatedAt = "",
        )

        private val model = MainCollectionModel(
            id = 1,
            title = "Android",
            imageSrc = "https://example.com/android.png",
            keywords = listOf("Kotlin"),
            specializations = listOf("Mobile"),
            questionsCount = 12,
            isFree = true,
        )

        override fun testCases(): List<MainCollectionDataToDomainMapperTestCase> =
            listOf(
                MainCollectionDataToDomainMapperTestCase(
                    dataToTest = response(dto, dto.copy(id = 2, title = "Web")),
                    expectedResult = listOf(model, model.copy(id = 2, title = "Web")),
                ),
                MainCollectionDataToDomainMapperTestCase(
                    dataToTest = response(),
                    expectedResult = emptyList(),
                ),
                MainCollectionDataToDomainMapperTestCase(
                    dataToTest = response(
                        dto.copy(
                            keywords = null,
                            imageSrc = null,
                            specializations = emptyList(),
                            questionsCount = 0,
                            isFree = false,
                        ),
                    ),
                    expectedResult = listOf(
                        model.copy(
                            keywords = emptyList(),
                            imageSrc = null,
                            specializations = emptyList(),
                            questionsCount = 0,
                            isFree = false,
                        ),
                    ),
                ),
            )

        private fun response(vararg items: GetCollectionResponse) = GetCollectionsResponse(
            page = 1,
            limit = 2,
            data = items.toList(),
            total = items.size,
        )
    }
}
