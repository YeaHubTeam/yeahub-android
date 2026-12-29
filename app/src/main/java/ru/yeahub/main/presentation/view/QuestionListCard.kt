package ru.yeahub.main.presentation.view

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import ru.yeahub.main.presentation.style.innerCardShadowColor
import ru.yeahub.main.presentation.style.questionMetricLabelStyle
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun QuestionListCard(
    state: MainScreenState.Content.Questions,
    onLearnClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(377.dp)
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
            text = stringResource(R.string.main_questions_title),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            when (state.status) {
                SectionStatus.LOADING -> {
                    CircularProgressIndicator(
                        color = Theme.colors.purple700,
                    )
                }

                SectionStatus.CONTENT -> {
                    Column(
                        modifier = Modifier.align(Alignment.TopStart),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        state.items.forEach { question ->
                            QuestionPreviewCard(
                                question = question,
                            )
                        }
                    }
                }

                SectionStatus.EMPTY -> {
                    Text(
                        text = stringResource(R.string.main_questions_empty),
                        style = Theme.typography.body3,
                        color = Theme.colors.black500,
                    )
                }

                SectionStatus.ERROR -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.main_questions_error),
                            style = Theme.typography.body3,
                            color = Theme.colors.black500,
                        )

                        MainActionButton(
                            text = stringResource(R.string.main_questions_retry),
                            onClick = onRetryClick,
                        )
                    }
                }
            }
        }

        if (state.status == SectionStatus.CONTENT) {
            MainActionButton(
                text = stringResource(R.string.main_learn),
                onClick = onLearnClick,
                modifier = Modifier.align(Alignment.End),
            )
        }
    }
}

@Composable
private fun QuestionPreviewCard(
    question: MainScreenState.Content.Question,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(81.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = innerCardShadowColor,
                spotColor = innerCardShadowColor,
            )
            .background(
                color = Theme.colors.white900,
                shape = RoundedCornerShape(12.dp),
            )
            .padding(
                start = 12.dp,
                top = 8.dp,
                end = 12.dp,
                bottom = 12.dp,
            ),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = question.title,
            style = Theme.typography.body3,
            color = Theme.colors.black900,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            QuestionMetric(
                titleRes = R.string.main_rating,
                value = question.rating,
                modifier = Modifier.width(106.dp),
            )
            QuestionMetric(
                titleRes = R.string.main_difficulty,
                value = question.difficulty,
                modifier = Modifier.width(122.dp),
            )
        }
    }
}

@Composable
private fun QuestionMetric(
    @StringRes titleRes: Int,
    value: Number?,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .height(32.dp)
            .background(
                color = Theme.colors.black10,
                shape = RoundedCornerShape(4.dp),
            )
            .padding(
                start = 12.dp,
                top = 4.dp,
                end = 12.dp,
                bottom = 4.dp,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(titleRes),
            style = questionMetricLabelStyle,
            color = Theme.colors.black800,
            maxLines = 1,
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .requiredSize(24.dp)
                .background(
                    color = Theme.colors.purple700,
                    shape = RoundedCornerShape(4.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = value?.toString() ?: stringResource(R.string.main_metric_unavailable),
                style = questionMetricLabelStyle,
                color = Theme.colors.white900,
                maxLines = 1,
            )
        }
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun QuestionListCardPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            QuestionListCard(
                state = MainScreenState.Content.Questions(
                    status = SectionStatus.EMPTY,
                    items = emptyList(),
                ),
                onLearnClick = {},
                onRetryClick = {},
            )
        }
    }
}
