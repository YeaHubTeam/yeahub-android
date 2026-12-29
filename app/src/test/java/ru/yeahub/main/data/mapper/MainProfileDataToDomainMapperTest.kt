package ru.yeahub.main.data.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainProfileModel
import ru.yeahub.network_api.models.GetAuthProfileResponse
import ru.yeahub.test.TestArgumentsProvider

class MainProfileDataToDomainMapperTest {

    @ParameterizedTest
    @ArgumentsSource(MainProfileDataToDomainMapperArgumentsProvider::class)
    fun `should map avatar and active profile id`(
        testCase: MainProfileDataToDomainMapperTestCase,
    ) {
        val actual = MainProfileDataToDomainMapper().map(testCase.dataToTest)
        assertEquals(testCase.expectedResult, actual)
    }

    data class MainProfileDataToDomainMapperTestCase(
        val dataToTest: GetAuthProfileResponse,
        val expectedResult: MainProfileModel,
    )

    class MainProfileDataToDomainMapperArgumentsProvider :
        TestArgumentsProvider<MainProfileDataToDomainMapperTestCase>() {

        private val avatar = "https://example.com/avatar.png"
        private val active = GetAuthProfileResponse.Profile(id = "active", isActive = true)
        private val inactive = GetAuthProfileResponse.Profile(id = "inactive", isActive = false)

        override fun testCases(): List<MainProfileDataToDomainMapperTestCase> =
            listOf(
                MainProfileDataToDomainMapperTestCase(
                    dataToTest = GetAuthProfileResponse(avatar, listOf(inactive, active)),
                    expectedResult = MainProfileModel(avatar, "active"),
                ),
                MainProfileDataToDomainMapperTestCase(
                    dataToTest = GetAuthProfileResponse(null, listOf(active)),
                    expectedResult = MainProfileModel(null, "active"),
                ),
                MainProfileDataToDomainMapperTestCase(
                    dataToTest = GetAuthProfileResponse(avatar, listOf(inactive, active.copy(isActive = null))),
                    expectedResult = MainProfileModel(avatar, null),
                ),
                MainProfileDataToDomainMapperTestCase(
                    dataToTest = GetAuthProfileResponse(" ", emptyList()),
                    expectedResult = MainProfileModel(null, null),
                ),
                MainProfileDataToDomainMapperTestCase(
                    dataToTest = GetAuthProfileResponse(null, listOf(active.copy(id = " "))),
                    expectedResult = MainProfileModel(null, null),
                ),
            )
    }
}
