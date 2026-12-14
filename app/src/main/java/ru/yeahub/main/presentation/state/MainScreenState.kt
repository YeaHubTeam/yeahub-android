package ru.yeahub.main.presentation.state

import androidx.annotation.StringRes

sealed interface MainScreenState {

    data object Initial : MainScreenState

    data object Loading : MainScreenState

    data class Content(
        val trainer: Trainer,
        val statistics: Statistics,
        val questions: Questions,
        val history: History,
        val collections: Collections,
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
            @StringRes val questionRes: Int,
            val rating: Int,
            val difficulty: Int,
            val itemCount: Int,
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

    data object Error : MainScreenState
}
