package ru.yeahub.main.presentation.state

sealed interface MainScreenState {

    data object Initial : MainScreenState

    data class Content(
        val avatarUrl: String? = null,
        val isRefreshing: Boolean = false,
        val trainer: Trainer? = null,
        val statistics: Statistics? = null,
        val questions: Questions = Questions(),
        val history: History? = null,
        val collections: Collections = Collections(),
    ) : MainScreenState {

        fun withoutPersonalData(): Content =
            copy(avatarUrl = null, trainer = null, statistics = null, history = null)

        data class Trainer(
            val status: SectionStatus = SectionStatus.LOADING,
            val quizId: String? = null,
            val currentQuestion: Int = 0,
            val questionsCount: Int = 0,
            val question: String = "",
        ) {
            val progress: Float =
                if (questionsCount == 0) 0f else currentQuestion.toFloat() / questionsCount
        }

        data class Statistics(
            val status: SectionStatus = SectionStatus.LOADING,
            val progress: Int = 0,
            val total: Int = 0,
            val new: Int = 0,
            val inProgress: Int = 0,
            val learned: Int = 0,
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
            val status: SectionStatus = SectionStatus.LOADING,
            val items: List<HistoryItem> = emptyList(),
        )

        data class HistoryItem(
            val id: String,
            val date: String?,
            val number: Int?,
            val correctAnswers: Int?,
            val incorrectAnswers: Int?,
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