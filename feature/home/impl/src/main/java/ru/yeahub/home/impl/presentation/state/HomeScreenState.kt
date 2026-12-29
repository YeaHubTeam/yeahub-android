package ru.yeahub.home.impl.presentation.state

import ru.yeahub.home.impl.presentation.model.CollectionUiModel
import ru.yeahub.home.impl.presentation.model.InterviewHistoryUiModel
import ru.yeahub.home.impl.presentation.model.InterviewStatsUiModel
import ru.yeahub.home.impl.presentation.model.InterviewTrainingUiModel
import ru.yeahub.home.impl.presentation.model.QuestionUiModel

data class HomeScreenState(
    val training: SectionState<InterviewTrainingUiModel>,
    val interviewStats: SectionState<InterviewStatsUiModel>,
    val questions: SectionState<List<QuestionUiModel>>,
    val interviewHistory: SectionState<List<InterviewHistoryUiModel>>,
    val collections: SectionState<List<CollectionUiModel>>,
) {
    fun getSectionState(section: HomeSection): SectionState<*> {
        return when (section) {
            HomeSection.TRAINING -> training
            HomeSection.INTERVIEW_STATS -> interviewStats
            HomeSection.QUESTIONS -> questions
            HomeSection.INTERVIEW_HISTORY -> interviewHistory
            HomeSection.COLLECTIONS -> collections
        }
    }

    companion object {
        val Loading = HomeScreenState(
            training = SectionState.Loading,
            interviewStats = SectionState.Loading,
            questions = SectionState.Loading,
            interviewHistory = SectionState.Loading,
            collections = SectionState.Loading,
        )
    }
}
