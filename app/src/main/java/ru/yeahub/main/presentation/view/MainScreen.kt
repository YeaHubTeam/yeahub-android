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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.intents.MainScreenEvent
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.SectionStatus
import ru.yeahub.main.presentation.viewmodel.MainScreenViewModel

@Composable
fun MainRoute(
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = koinViewModel(),
) {
    val screenState by viewModel.screenState.collectAsStateWithLifecycle()

    when (val state = screenState) {
        MainScreenState.Initial -> Unit

        is MainScreenState.Content -> {
            MainScreen(
                state = state,
                onEvent = viewModel::onEvent,
                modifier = modifier,
            )
        }
    }
}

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
        MainHeader(avatarUrl = state.avatarUrl)

        val trainer = state.trainer
        if (trainer == null) {
            PersonalSectionPlaceholder(titleRes = R.string.main_interview_trainer_title)
        } else {
            InterviewTrainerCard(
                currentQuestion = trainer.currentQuestion,
                questionsCount = trainer.questionsCount,
                progress = trainer.progress,
                questionRes = trainer.questionRes,
                onInterviewClick = { onEvent(MainScreenEvent.Todo) },
            )
        }

        val statistics = state.statistics
        if (statistics == null) {
            PersonalSectionPlaceholder(titleRes = R.string.main_interview_statistics_title)
        } else {
            InterviewStatisticsCard(
                progress = statistics.progress,
                total = statistics.total,
                new = statistics.new,
                inProgress = statistics.inProgress,
                learned = statistics.learned,
                onInterviewClick = { onEvent(MainScreenEvent.Todo) },
            )
        }

        QuestionListCard(
            state = state.questions,
            onLearnClick = { onEvent(MainScreenEvent.Todo) },
            onRetryClick = { onEvent(MainScreenEvent.RetryQuestions) },
        )

        val history = state.history
        if (history == null) {
            PersonalSectionPlaceholder(titleRes = R.string.main_history_title)
        } else {
            InterviewHistoryCard(
                dateRes = history.dateRes,
                itemCount = history.itemCount,
                correctAnswers = history.correctAnswers,
                incorrectAnswers = history.incorrectAnswers,
                onMoreClick = { onEvent(MainScreenEvent.Todo) },
            )
        }

        CollectionsCard(
            state = state.collections,
            onMoreClick = { onEvent(MainScreenEvent.Todo) },
            onRetryClick = { onEvent(MainScreenEvent.RetryCollections) },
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
                    status = SectionStatus.CONTENT,
                    items = listOf(
                        MainScreenState.Content.Question(
                            id = 1L,
                            title = stringResource(R.string.main_sample_question),
                            rating = 4,
                            difficulty = 10L,
                        ),
                        MainScreenState.Content.Question(
                            id = 2L,
                            title = stringResource(R.string.main_sample_question),
                            rating = 5,
                            difficulty = 7L,
                        ),
                        MainScreenState.Content.Question(
                            id = 3L,
                            title = stringResource(R.string.main_sample_question),
                            rating = 3,
                            difficulty = 6L,
                        ),
                    ),
                ),
                history = MainScreenState.Content.History(
                    dateRes = R.string.main_sample_interview_date,
                    itemCount = 4,
                    correctAnswers = 45,
                    incorrectAnswers = 15,
                ),
                collections = previewCollectionsState(),
            ),
            onEvent = {},
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
