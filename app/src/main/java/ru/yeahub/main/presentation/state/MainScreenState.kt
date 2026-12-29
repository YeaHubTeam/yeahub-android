package ru.yeahub.main.presentation.state

sealed interface MainScreenState {

    data object Initial : MainScreenState

    enum class SectionStatus {
        LOADING,
        CONTENT,
        EMPTY,
        ERROR,
    }

    data class Content(
        val avatarUrl: String?,
        val isRefreshing: Boolean,
        val trainer: Trainer?,
        val statistics: Statistics?,
        val questions: Questions,
        val history: History?,
        val collections: Collections,
    ) : MainScreenState {

        data class Trainer(
            val status: SectionStatus,
            val quizId: String?,
            val currentQuestion: Int,
            val questionsCount: Int,
            val question: String,
        ) {
            val progress: Float =
                if (questionsCount == 0) 0f else currentQuestion.toFloat() / questionsCount
        }

        data class Statistics(
            val status: SectionStatus,
            val progress: Int,
            val total: Int,
            val new: Int,
            val inProgress: Int,
            val learned: Int,
        )

        data class Questions(
            val status: SectionStatus,
            val items: List<Question>,
        )

        data class Question(
            val id: Long,
            val title: String,
            val rating: Int?,
            val difficulty: Long?,
        )

        data class History(
            val status: SectionStatus,
            val items: List<HistoryItem>,
        )

        data class HistoryItem(
            val id: String,
            val date: String?,
            val number: Int?,
            val correctAnswers: Int?,
            val incorrectAnswers: Int?,
        )

        data class Collections(
            val status: SectionStatus,
            val items: List<CollectionItem>,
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