package ru.yeahub.main.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun InterviewTrainerCard(
    state: MainScreenState.Content.Trainer,
    onRetryClick: () -> Unit,
    onInterviewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (state.status == SectionStatus.CONTENT) 176.dp else 0.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = Theme.colors.mainShadow,
                spotColor = Theme.colors.mainShadow,
            )
            .background(
                color = Theme.colors.white900,
                shape = RoundedCornerShape(16.dp),
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(
            text = stringResource(R.string.main_interview_trainer_title),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        Spacer(modifier = Modifier.height(12.dp))
        when (state.status) {
            SectionStatus.LOADING -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    color = Theme.colors.purple700,
                )
            }

            SectionStatus.CONTENT -> {
                InterviewProgressBar(progress = state.progress)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(
                        R.string.main_quiz_progress,
                        state.currentQuestion,
                        state.questionsCount,
                    ),
                    style = Theme.typography.body2Accent,
                    color = Theme.colors.black500,
                    maxLines = 1,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = state.question,
                    style = Theme.typography.body3Accent,
                    color = Theme.colors.black900,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Spacer(modifier = Modifier.weight(1f))
                MainActionButton(
                    text = stringResource(R.string.main_start_interview),
                    onClick = onInterviewClick,
                    modifier = Modifier.align(Alignment.End),
                )
            }

            SectionStatus.EMPTY -> {
                Text(
                    text = stringResource(R.string.main_trainer_empty),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
            }

            SectionStatus.ERROR -> {
                Text(
                    text = stringResource(R.string.main_trainer_error),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
                Spacer(modifier = Modifier.height(16.dp))
                MainActionButton(
                    text = stringResource(R.string.main_trainer_retry),
                    onClick = onRetryClick,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                )
            }
        }
    }
}

@Composable
private fun InterviewProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Theme.colors.purple300),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Theme.colors.purple700),
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun InterviewTrainerCardPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            InterviewTrainerCard(
                state = previewTrainerState(),
                onRetryClick = {},
                onInterviewClick = {},
            )
        }
    }
}

@Composable
internal fun previewTrainerState(): MainScreenState.Content.Trainer =
    MainScreenState.Content.Trainer(
        status = SectionStatus.CONTENT,
        quizId = null,
        currentQuestion = 10,
        questionsCount = 45,
        question = stringResource(R.string.main_sample_question),
    )
