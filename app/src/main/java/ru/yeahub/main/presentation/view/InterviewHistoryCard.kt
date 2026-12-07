package ru.yeahub.main.presentation.view

import androidx.annotation.DrawableRes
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.style.historyDateTextStyle
import ru.yeahub.main.presentation.style.historyTitleTextStyle
import ru.yeahub.main.presentation.style.innerCardShadowColor
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun InterviewHistoryCard(
    @StringRes dateRes: Int,
    itemCount: Int,
    correctAnswers: Int,
    incorrectAnswers: Int,
    onMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(554.dp)
            .background(
                color = Theme.colors.white900,
                shape = RoundedCornerShape(16.dp),
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.End,
    ) {
        Text(
            text = stringResource(R.string.main_history_title),
            modifier = Modifier.fillMaxWidth(),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            repeat(itemCount) { index ->
                InterviewHistoryItem(
                    dateRes = dateRes,
                    interviewNumber = index + 1,
                    correctAnswers = correctAnswers,
                    incorrectAnswers = incorrectAnswers,
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        MainActionButton(
            text = stringResource(R.string.main_more),
            onClick = onMoreClick,
        )
    }
}

@Composable
private fun InterviewHistoryItem(
    @StringRes dateRes: Int,
    interviewNumber: Int,
    correctAnswers: Int,
    incorrectAnswers: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(102.dp)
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
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(dateRes),
            style = historyDateTextStyle,
            color = Theme.colors.black400,
            maxLines = 1,
        )
        Text(
            text = stringResource(R.string.main_interview_number, interviewNumber),
            style = historyTitleTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )
        InterviewResult(
            correctAnswers = correctAnswers,
            incorrectAnswers = incorrectAnswers,
        )
    }
}

@Composable
private fun InterviewResult(
    correctAnswers: Int,
    incorrectAnswers: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(R.string.main_result),
            style = historyDateTextStyle,
            color = Theme.colors.black400,
            maxLines = 1,
        )
        InterviewResultValue(
            icon = R.drawable.up_arrow,
            value = correctAnswers,
        )
        InterviewResultValue(
            icon = R.drawable.down_arrow,
            value = incorrectAnswers,
        )
    }
}

@Composable
private fun InterviewResultValue(
    @DrawableRes icon: Int,
    value: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color.Unspecified,
        )
        Text(
            text = value.toString(),
            style = historyDateTextStyle,
            color = Theme.colors.black600,
            maxLines = 1,
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun InterviewHistoryCardPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            InterviewHistoryCard(
                dateRes = R.string.main_sample_interview_date,
                itemCount = 4,
                correctAnswers = 45,
                incorrectAnswers = 15,
                onMoreClick = {},
            )
        }
    }
}
