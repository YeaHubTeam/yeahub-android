package ru.yeahub.main.presentation.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ArgumentsSource
import ru.yeahub.main.domain.entity.MainTrainerModel
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import ru.yeahub.test.TestArgumentsProvider

class MainTrainerStateMapperTest {

    @ParameterizedTest
    @ArgumentsSource(TrainerStateArgumentsProvider::class)
    fun `should map active quiz to trainer state and progress`(testCase: TrainerStateTestCase) {
        val result = MainScreenMapper().getTrainerState(testCase.dataToTest)
        assertEquals(testCase.expectedResult, result)
        assertEquals(testCase.expectedProgress, result.progress)
    }

    data class TrainerStateTestCase(
        val dataToTest: MainTrainerModel?,
        val expectedResult: MainScreenState.Content.Trainer,
        val expectedProgress: Float,
    )

    class TrainerStateArgumentsProvider : TestArgumentsProvider<TrainerStateTestCase>() {

        override fun testCases(): List<TrainerStateTestCase> =
            listOf(
                TrainerStateTestCase(
                    dataToTest = null,
                    expectedResult = MainScreenState.Content.Trainer(status = SectionStatus.EMPTY),
                    expectedProgress = 0f,
                ),
                TrainerStateTestCase(
                    dataToTest = MainTrainerModel("quiz", "Question", 2, 4),
                    expectedResult = MainScreenState.Content.Trainer(
                        status = SectionStatus.CONTENT,
                        quizId = "quiz",
                        currentQuestion = 2,
                        questionsCount = 4,
                        question = "Question",
                    ),
                    expectedProgress = 0.5f,
                ),
            )
    }
}
