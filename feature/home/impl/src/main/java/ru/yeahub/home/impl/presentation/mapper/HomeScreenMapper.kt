package ru.yeahub.home.impl.presentation.mapper

import ru.yeahub.home.impl.domain.model.CollectionModel
import ru.yeahub.home.impl.domain.model.InterviewHistoryModel
import ru.yeahub.home.impl.domain.model.InterviewStatsModel
import ru.yeahub.home.impl.domain.model.InterviewTrainingModel
import ru.yeahub.home.impl.domain.model.QuestionModel
import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel
import ru.yeahub.home.impl.presentation.state.HomeScreenState
import ru.yeahub.home.impl.presentation.state.SectionState
import ru.yeahub.ui.R as CoreUiR

class HomeScreenMapper {
    private val isoDate = Regex("""(\d{4})-(\d{2})-(\d{2})(?:T.*)?""")

    fun getScreenState(
        training: SectionState<InterviewTrainingModel>,
        interviewStats: SectionState<InterviewStatsModel>,
        questions: SectionState<List<QuestionModel>>,
        interviewHistory: SectionState<List<InterviewHistoryModel>>,
        collections: SectionState<List<CollectionModel>>,
    ): HomeScreenState {
        return HomeScreenState(
            training = training.mapContent { it.toUiModel() },
            interviewStats = interviewStats.mapContent { it.toUiModel() },
            questions = questions.mapContent { items -> items.map { it.toUiModel() } },
            interviewHistory = interviewHistory.mapContent { items -> items.map { it.toUiModel() } },
            collections = collections.mapContent { items -> items.map { it.toUiModel() } },
        )
    }

    private fun <T, R> SectionState<T>.mapContent(
        transform: (T) -> R,
    ): SectionState<R> {
        return when (this) {
            is SectionState.Loading -> SectionState.Loading
            is SectionState.Error -> SectionState.Error
            is SectionState.Content -> SectionState.Content(transform(data))
        }
    }

    private fun CollectionModel.toUiModel(): CollectionUiModel =
        CollectionUiModel(
            imageRes = CoreUiR.drawable.product_image,
            imageUrl = imageRes,
            tags = tags.orEmpty(),
            title = title,
            isForParticipants = !isFree,
            questionsCount = questionsCount,
            additionalTags = additionalTags.orEmpty(),
        )

    private fun InterviewHistoryModel.toUiModel(): InterviewHistoryUiModel =
        InterviewHistoryUiModel(
            interviewDate = isoDate.matchEntire(interviewDate)?.destructured?.let { (year, month, day) ->
                "$day/$month/$year"
            } ?: interviewDate,
            interviewNumber = interviewNumber?.toString(),
            positiveCount = positiveCount,
            negativeCount = negativeCount,
        )

    private fun InterviewStatsModel.toUiModel(): InterviewStatsUiModel =
        InterviewStatsUiModel(
            chartPercent = chartPercent,
            total = total,
            new = new,
            inProcess = inProcess,
            studied = studied,
        )

    private fun InterviewTrainingModel.toUiModel(): InterviewTrainingUiModel =
        InterviewTrainingUiModel(
            questionText = questionText,
            currentQuestionNumber = currentQuestionNumber,
            totalQuestions = totalQuestions,
        )

    private fun QuestionModel.toUiModel(): QuestionUiModel =
        QuestionUiModel(
            question = question,
            rating = rating,
            complexity = complexity,
        )
}
