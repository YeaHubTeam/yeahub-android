package ru.yeahub.main.presentation.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun InterviewStatisticsCard(
    progress: Int,
    total: Int,
    new: Int,
    inProgress: Int,
    learned: Int,
    onInterviewClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(411.dp)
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
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.main_interview_statistics_title),
            modifier = Modifier.fillMaxWidth(),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        InterviewCircularProgress(progress = progress)
        InterviewStatistics(
            total = total,
            new = new,
            inProgress = inProgress,
            learned = learned,
        )

        MainActionButton(
            text = stringResource(R.string.main_start_interview),
            onClick = onInterviewClick,
            modifier = Modifier.align(Alignment.End),
        )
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
                progress = 75,
                total = 20,
                new = 50,
                inProgress = 120,
                learned = 12,
                onInterviewClick = {},
            )
        }
    }
}
