package ru.yeahub.main.presentation.style

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private const val INTERVIEW_PROGRESS_TRACK_COLOR_VALUE = 0xFFFFE7AE
private const val INTERVIEW_PROGRESS_CENTER_COLOR_VALUE = 0xFFFFFAEC
private const val INNER_CARD_SHADOW_COLOR_VALUE = 0x406A6376
private const val COLLECTION_TAG_TEXT_COLOR_VALUE = 0xFF008616

internal val interviewProgressTrackColor = Color(INTERVIEW_PROGRESS_TRACK_COLOR_VALUE)
internal val interviewProgressCenterColor = Color(INTERVIEW_PROGRESS_CENTER_COLOR_VALUE)
internal val innerCardShadowColor = Color(INNER_CARD_SHADOW_COLOR_VALUE)
internal val collectionTagTextColor = Color(COLLECTION_TAG_TEXT_COLOR_VALUE)

internal val questionMetricLabelStyle = TextStyle(
    fontSize = 12.sp,
    lineHeight = 14.4.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.Normal,
)

internal val mainActionTextStyle = TextStyle(
    fontSize = 16.sp,
    lineHeight = 24.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.SemiBold,
)

internal val sectionHeadingTextStyle = TextStyle(
    fontSize = 18.sp,
    lineHeight = 21.6.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_display_medium),
    ),
    fontWeight = FontWeight.Medium,
)

internal val historyDateTextStyle = TextStyle(
    fontSize = 14.sp,
    lineHeight = 16.8.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.Normal,
)

internal val historyTitleTextStyle = TextStyle(
    fontSize = 16.sp,
    lineHeight = 20.8.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.SemiBold,
)

internal val collectionTagTextStyle = TextStyle(
    fontSize = 12.sp,
    lineHeight = 14.4.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.SemiBold,
)

internal val collectionTitleTextStyle = TextStyle(
    fontSize = 16.sp,
    lineHeight = 20.8.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.Medium,
)

internal val collectionInfoTextStyle = TextStyle(
    fontSize = 14.sp,
    lineHeight = 16.8.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.Normal,
)

internal val collectionCategoryTextStyle = TextStyle(
    fontSize = 16.sp,
    lineHeight = 20.8.sp,
    fontFamily = FontFamily(
        Font(ru.yeahub.ui.R.font.sf_pro_text_regular),
    ),
    fontWeight = FontWeight.Normal,
)
