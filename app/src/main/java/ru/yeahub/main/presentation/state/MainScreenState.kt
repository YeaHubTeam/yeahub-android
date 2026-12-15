package ru.yeahub.main.presentation.state

import androidx.annotation.StringRes

sealed interface MainScreenState {

    data object Initial : MainScreenState

    data class Content(
        val trainer: Trainer? = null,
        val statistics: Statistics? = null,
        val questions: Questions = Questions(),
        val history: History? = null,
        val collections: Collections? = null,
    ) : MainScreenState {

        data class Trainer(
            val currentQuestion: Int,
            val questionsCount: Int,
            @StringRes val questionRes: Int,
        ) {
            val progress: Float =
                if (questionsCount == 0) 0f else currentQuestion.toFloat() / questionsCount
        }

        data class Statistics(
            val progress: Int,
            val total: Int,
            val new: Int,
            val inProgress: Int,
            val learned: Int,
        )

        data class Questions(
            val status: SectionStatus = SectionStatus.LOADING,
            val items: List<Question> = emptyList(),
        )

        data class Question(
            val id: Long,
            val title: String,
            val rating: Int?,
            val difficulty: Long?,
        )

        data class History(
            @StringRes val dateRes: Int,
            val itemCount: Int,
            val correctAnswers: Int,
            val incorrectAnswers: Int,
        )

        data class Collections(
            val itemCount: Int,
            @StringRes val titleRes: Int,
            val tagResIds: List<Int>,
            val questionsCount: Int,
            @StringRes val firstCategoryRes: Int,
            @StringRes val secondCategoryRes: Int,
        )
    }
}