package ru.yeahub.main.presentation.state

import androidx.annotation.StringRes

sealed interface MainScreenState {

    data object Initial : MainScreenState

    data class Content(
        val avatarUrl: String? = null,
        val trainer: Trainer? = null,
        val statistics: Statistics? = null,
        val questions: Questions = Questions(),
        val history: History? = null,
        val collections: Collections = Collections(),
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
            val status: SectionStatus = SectionStatus.LOADING,
            val items: List<CollectionItem> = emptyList(),
        )

        data class CollectionItem(
            val id: Int,
            val title: String,
            val imageUrl: String?,
            val tags: List<String>,
            val categories: List<String>,
            val questionsCount: Int,
            val isFree: Boolean,
        )
    }
}