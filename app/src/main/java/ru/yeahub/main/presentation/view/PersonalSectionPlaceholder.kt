package ru.yeahub.main.presentation.view

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun PersonalSectionPlaceholder(
    @StringRes titleRes: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Theme.colors.white900, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(titleRes),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
        )
        Text(
            text = stringResource(R.string.main_metric_unavailable),
            style = Theme.typography.body3,
            color = Theme.colors.black500,
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun PersonalSectionPlaceholderPreview() {
    YeaHubTheme {
        PersonalSectionPlaceholder(
            titleRes = R.string.main_history_title,
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        )
    }
}
