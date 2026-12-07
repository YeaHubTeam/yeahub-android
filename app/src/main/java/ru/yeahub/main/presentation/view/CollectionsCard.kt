package ru.yeahub.main.presentation.view

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.yeahub.R
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.style.collectionCategoryTextStyle
import ru.yeahub.main.presentation.style.collectionInfoTextStyle
import ru.yeahub.main.presentation.style.collectionTagTextColor
import ru.yeahub.main.presentation.style.collectionTagTextStyle
import ru.yeahub.main.presentation.style.collectionTitleTextStyle
import ru.yeahub.main.presentation.style.innerCardShadowColor
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun CollectionsCard(
    itemCount: Int,
    @StringRes titleRes: Int,
    tagResIds: List<Int>,
    questionsCount: Int,
    @StringRes firstCategoryRes: Int,
    @StringRes secondCategoryRes: Int,
    onMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = Theme.colors.white900,
                shape = RoundedCornerShape(16.dp),
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.End,
    ) {
        Text(
            text = stringResource(R.string.main_collections_title),
            modifier = Modifier.fillMaxWidth(),
            style = sectionHeadingTextStyle,
            color = Theme.colors.black900,
            maxLines = 1,
        )

        Spacer(modifier = Modifier.height(16.dp))

        repeat(itemCount) { index ->
            CollectionPreviewCard(
                titleRes = titleRes,
                tagResIds = tagResIds,
                questionsCount = questionsCount,
                firstCategoryRes = firstCategoryRes,
                secondCategoryRes = secondCategoryRes,
            )
            if (index != itemCount - 1) {
                Spacer(modifier = Modifier.height(16.dp))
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
private fun CollectionPreviewCard(
    @StringRes titleRes: Int,
    tagResIds: List<Int>,
    questionsCount: Int,
    @StringRes firstCategoryRes: Int,
    @StringRes secondCategoryRes: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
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
        CollectionImagePlaceholder()
        CollectionTags(tagResIds = tagResIds)

        Text(
            text = stringResource(titleRes),
            style = collectionTitleTextStyle,
            color = Theme.colors.black900,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        CollectionInformation(questionsCount = questionsCount)

        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(firstCategoryRes),
                style = collectionCategoryTextStyle,
                color = Theme.colors.black500,
                maxLines = 1,
            )
            Text(
                text = stringResource(secondCategoryRes),
                style = collectionCategoryTextStyle,
                color = Theme.colors.black500,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun CollectionImagePlaceholder(
    modifier: Modifier = Modifier,
) {
    Image(
        painter = painterResource(R.drawable.placeholders),
        contentDescription = null,
        modifier = modifier
            .fillMaxWidth()
            .height(302.dp)
            .clip(RoundedCornerShape(12.dp)),
        contentScale = ContentScale.Crop,
    )
}

@Composable
private fun CollectionTags(
    tagResIds: List<Int>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        tagResIds.forEach { tagRes ->
            Text(
                text = stringResource(tagRes),
                modifier = Modifier
                    .background(
                        color = Theme.colors.green007,
                        shape = RoundedCornerShape(12.dp),
                    )
                    .padding(
                        horizontal = 8.dp,
                        vertical = 2.dp,
                    ),
                style = collectionTagTextStyle,
                color = collectionTagTextColor,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun CollectionInformation(
    questionsCount: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CollectionInformationItem(
            icon = R.drawable.stars_minimalistic,
            text = stringResource(R.string.main_for_participants),
        )
        CollectionInformationItem(
            icon = R.drawable.question_square,
            text = stringResource(R.string.main_questions_count, questionsCount),
        )
    }
}

@Composable
private fun CollectionInformationItem(
    @DrawableRes icon: Int,
    text: String,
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
            modifier = Modifier.size(20.dp),
            tint = Color.Unspecified,
        )
        Text(
            text = text,
            style = collectionInfoTextStyle,
            color = Theme.colors.purple700,
            maxLines = 1,
        )
    }
}

@Suppress("UnusedPrivateMember")
@Preview(
    name = "Collections",
    widthDp = 390,
    heightDp = 1122,
    showBackground = true,
)
@Composable
private fun CollectionsCardPreview() {
    YeaHubTheme {
        Box(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(16.dp),
        ) {
            CollectionsCard(
                itemCount = 2,
                titleRes = R.string.main_sample_collection_title,
                tagResIds = listOf(
                    R.string.main_tag_frontend,
                    R.string.main_tag_mobile,
                    R.string.main_tag_mobile,
                ),
                questionsCount = 30,
                firstCategoryRes = R.string.main_category_software_tester,
                secondCategoryRes = R.string.main_category_fullstack,
                onMoreClick = {},
            )
        }
    }
}
