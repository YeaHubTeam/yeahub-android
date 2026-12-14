package ru.yeahub.main.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.intents.MainScreenEvent
import ru.yeahub.main.presentation.state.MainScreenState

@Composable
fun MainScreen(
    state: MainScreenState.Content,
    onEvent: (MainScreenEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Theme.colors.black10)
            .verticalScroll(rememberScrollState())
            .padding(
                start = 16.dp,
                top = 29.dp,
                end = 16.dp,
                bottom = 29.dp,
            ),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        MainHeader()

        InterviewTrainerCard(
            currentQuestion = state.trainer.currentQuestion,
            questionsCount = state.trainer.questionsCount,
            progress = state.trainer.progress,
            questionRes = state.trainer.questionRes,
            onInterviewClick = { onEvent(MainScreenEvent.Todo) },
        )

        InterviewStatisticsCard(
            progress = state.statistics.progress,
            total = state.statistics.total,
            new = state.statistics.new,
            inProgress = state.statistics.inProgress,
            learned = state.statistics.learned,
            onInterviewClick = { onEvent(MainScreenEvent.Todo) },
        )

        QuestionListCard(
            questionRes = state.questions.questionRes,
            rating = state.questions.rating,
            difficulty = state.questions.difficulty,
            itemCount = state.questions.itemCount,
            onLearnClick = { onEvent(MainScreenEvent.Todo) },
        )

        InterviewHistoryCard(
            dateRes = state.history.dateRes,
            itemCount = state.history.itemCount,
            correctAnswers = state.history.correctAnswers,
            incorrectAnswers = state.history.incorrectAnswers,
            onMoreClick = { onEvent(MainScreenEvent.Todo) },
        )

        CollectionsCard(
            itemCount = state.collections.itemCount,
            titleRes = state.collections.titleRes,
            tagResIds = state.collections.tagResIds,
            questionsCount = state.collections.questionsCount,
            firstCategoryRes = state.collections.firstCategoryRes,
            secondCategoryRes = state.collections.secondCategoryRes,
            onMoreClick = { onEvent(MainScreenEvent.Todo) },
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun MainScreenPreview() {
    YeaHubTheme {
        MainScreen(
            state = MainScreenState.Content(
                trainer = MainScreenState.Content.Trainer(
                    currentQuestion = 10,
                    questionsCount = 45,
                    questionRes = R.string.main_sample_question,
                ),
                statistics = MainScreenState.Content.Statistics(
                    progress = 75,
                    total = 20,
                    new = 50,
                    inProgress = 120,
                    learned = 12,
                ),
                questions = MainScreenState.Content.Questions(
                    questionRes = R.string.main_sample_question,
                    rating = 4,
                    difficulty = 10,
                    itemCount = 3,
                ),
                history = MainScreenState.Content.History(
                    dateRes = R.string.main_sample_interview_date,
                    itemCount = 4,
                    correctAnswers = 45,
                    incorrectAnswers = 15,
                ),
                collections = MainScreenState.Content.Collections(
                    itemCount = 2,
                    titleRes = R.string.main_sample_collection_title,
                    tagResIds = listOf(
                        R.string.main_tag_frontend,
                        R.string.main_tag_mobile,
                        R.string.main_tag_mobile,
                    ),
                    questionsCount = 30,
                    firstCategoryRes = R.string.main_category_software_tester,
                    secondCategoryRes = R.string.main_category_fullstack,
                ),
            ),
            onEvent = {},
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
