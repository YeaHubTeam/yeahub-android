package ru.yeahub.main.presentation.view

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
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
import ru.yeahub.main.presentation.style.innerCardShadowColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun InterviewStatistics(
    total: Int,
    new: Int,
    inProgress: Int,
    learned: Int,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        InterviewStatisticItem(
            titleRes = R.string.main_statistic_total,
            value = total,
        )
        InterviewStatisticItem(
            titleRes = R.string.main_statistic_new,
            value = new,
        )
        InterviewStatisticItem(
            titleRes = R.string.main_statistic_in_progress,
            value = inProgress,
        )
        InterviewStatisticItem(
            titleRes = R.string.main_statistic_learned,
            value = learned,
        )
    }
}

@Composable
private fun InterviewStatisticItem(
    @StringRes titleRes: Int,
    value: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .widthIn(min = 60.dp)
            .heightIn(min = 48.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(8.dp),
                ambientColor = innerCardShadowColor,
                spotColor = innerCardShadowColor,
            )
            .background(
                color = Theme.colors.white900,
                shape = RoundedCornerShape(8.dp),
            )
            .padding(
                horizontal = 8.dp,
                vertical = 7.dp,
            ),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text(
            text = stringResource(titleRes),
            style = Theme.typography.body1,
            color = Theme.colors.black400,
            maxLines = 1,
        )
        Text(
            text = value.toString(),
            style = Theme.typography.body1,
            color = Theme.colors.black700,
            maxLines = 1,
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun InterviewStatisticsPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            InterviewStatistics(
                total = 20,
                new = 2,
                inProgress = 3,
                learned = 15,
            )
        }
    }
}
