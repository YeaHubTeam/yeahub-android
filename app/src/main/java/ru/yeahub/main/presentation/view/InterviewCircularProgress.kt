package ru.yeahub.main.presentation.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.example.staticPreview.StaticPreview
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.style.interviewProgressCenterColor
import ru.yeahub.main.presentation.style.interviewProgressTrackColor

private const val PERCENT_DIVISOR = 100f

@Composable
internal fun InterviewCircularProgress(
    progress: Int,
    modifier: Modifier = Modifier,
) {
    val normalizedProgress = (progress / PERCENT_DIVISOR).coerceIn(0f, 1f)
    val progressColor = Theme.colors.green800

    Box(
        modifier = modifier.size(241.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
        ) {
            val strokeWidth = 16.dp.toPx()

            drawArc(
                color = interviewProgressTrackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round,
                ),
            )

            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = 360f * normalizedProgress,
                useCenter = false,
                style = Stroke(
                    width = strokeWidth,
                    cap = StrokeCap.Round,
                ),
            )
        }

        Box(
            modifier = Modifier
                .size(209.dp)
                .background(
                    color = interviewProgressCenterColor,
                    shape = CircleShape,
                ),
        )

        Text(
            text = stringResource(R.string.main_interview_progress, progress),
            style = Theme.typography.body4,
            color = Theme.colors.black700,
            textAlign = TextAlign.Center,
        )
    }
}

@Suppress("UnusedPrivateMember")
@StaticPreview
@Composable
private fun InterviewCircularProgressPreview() {
    YeaHubTheme {
        InterviewCircularProgress(progress = 75)
    }
}
