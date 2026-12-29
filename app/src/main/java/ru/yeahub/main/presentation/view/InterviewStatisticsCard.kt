package ru.yeahub.main.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun InterviewStatisticsCard(
    state: MainScreenState.Content.Statistics,
    onRetryClick: () -> Unit,
    onInterviewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (state.status == SectionStatus.CONTENT) 411.dp else 0.dp)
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
        verticalArrangement = if (state.status == SectionStatus.CONTENT) {
            Arrangement.SpaceBetween
        } else {
            Arrangement.spacedBy(16.dp)
        },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.main_interview_statistics_title),
            modifier = Modifier.fillMaxWidth(),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        when (state.status) {
            SectionStatus.LOADING -> {
                CircularProgressIndicator(color = Theme.colors.purple700)
            }

            SectionStatus.CONTENT -> {
                InterviewCircularProgress(progress = state.progress)
                InterviewStatistics(
                    total = state.total,
                    new = state.new,
                    inProgress = state.inProgress,
                    learned = state.learned,
                )

                MainActionButton(
                    text = stringResource(R.string.main_start_interview),
                    onClick = onInterviewClick,
                    modifier = Modifier.align(Alignment.End),
                )
            }

            SectionStatus.EMPTY -> {
                Text(
                    text = stringResource(R.string.main_statistics_empty),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
            }

            SectionStatus.ERROR -> {
                Text(
                    text = stringResource(R.string.main_statistics_error),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
                MainActionButton(
                    text = stringResource(R.string.main_statistics_retry),
                    onClick = onRetryClick,
                )
            }
        }
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun InterviewStatisticsCardPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            InterviewStatisticsCard(
                state = previewStatisticsState(),
                onRetryClick = {},
                onInterviewClick = {},
            )
        }
    }
}

internal fun previewStatisticsState(): MainScreenState.Content.Statistics =
    MainScreenState.Content.Statistics(
        status = SectionStatus.CONTENT,
        progress = 75,
        total = 20,
        new = 2,
        inProgress = 3,
        learned = 15,
    )
