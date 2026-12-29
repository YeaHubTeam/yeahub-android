package ru.yeahub.main.presentation.view

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.yeahub.R
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.main.presentation.state.MainScreenState
import ru.yeahub.main.presentation.state.MainScreenState.SectionStatus
import ru.yeahub.main.presentation.style.collectionCategoryTextStyle
import ru.yeahub.main.presentation.style.collectionInfoTextStyle
import ru.yeahub.main.presentation.style.collectionTagTextColor
import ru.yeahub.main.presentation.style.collectionTagTextStyle
import ru.yeahub.main.presentation.style.collectionTitleTextStyle
import ru.yeahub.main.presentation.style.innerCardShadowColor
import ru.yeahub.main.presentation.style.sectionHeadingTextStyle

@Composable
internal fun CollectionsCard(
    state: MainScreenState.Content.Collections,
    onMoreClick: () -> Unit,
    onRetryClick: () -> Unit,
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
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.main_collections_title),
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
                state.items.forEach { item ->
                    CollectionPreviewCard(item = item)
                }

                MainActionButton(
                    text = stringResource(R.string.main_more),
                    onClick = onMoreClick,
                    modifier = Modifier.align(Alignment.End),
                )
            }

            SectionStatus.EMPTY -> {
                Text(
                    text = stringResource(R.string.main_collections_empty),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
            }

            SectionStatus.ERROR -> {
                Text(
                    text = stringResource(R.string.main_collections_error),
                    style = Theme.typography.body3,
                    color = Theme.colors.black500,
                )
                MainActionButton(
                    text = stringResource(R.string.main_collections_retry),
                    onClick = onRetryClick,
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CollectionPreviewCard(
    item: MainScreenState.Content.CollectionItem,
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
        CollectionImage(imageUrl = item.imageUrl)

        if (item.tags.isNotEmpty()) {
            CollectionTags(tags = item.tags)
        }

        Text(
            text = item.title,
            style = collectionTitleTextStyle,
            color = Theme.colors.black900,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )

        CollectionInformation(
            questionsCount = item.questionsCount,
        )

        if (item.categories.isNotEmpty()) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                item.categories.forEach { category ->
                    Text(
                        text = category,
                        style = collectionCategoryTextStyle,
                        color = Theme.colors.black500,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun CollectionImage(
    imageUrl: String?,
    modifier: Modifier = Modifier,
) {
    val placeholder = painterResource(R.drawable.placeholders)
    AsyncImage(
        model = imageUrl,
        placeholder = placeholder,
        fallback = placeholder,
        error = placeholder,
        contentDescription = null,
        modifier = modifier
            .fillMaxWidth()
            .height(302.dp)
            .clip(RoundedCornerShape(12.dp)),
        contentScale = ContentScale.Crop,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CollectionTags(
    tags: List<String>,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        tags.forEach { tag ->
            Text(
                text = tag,
                overflow = TextOverflow.Ellipsis,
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CollectionInformation(
    questionsCount: Int,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        CollectionInformationItem(
            icon = R.drawable.stars_minimalistic,
            text = stringResource(R.string.main_for_participants),
        )
        CollectionInformationItem(
            icon = R.drawable.question_square,
            text = pluralStringResource(R.plurals.main_questions_count, questionsCount, questionsCount),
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
                state = previewCollectionsState(),
                onMoreClick = {},
                onRetryClick = {},
            )
        }
    }
}

@Composable
internal fun previewCollectionsState(): MainScreenState.Content.Collections {
    val item = MainScreenState.Content.CollectionItem(
        id = 1,
        title = stringResource(R.string.main_sample_collection_title),
        imageUrl = null,
        tags = listOf(
            stringResource(R.string.main_tag_frontend),
            stringResource(R.string.main_tag_mobile),
        ),
        categories = listOf(
            stringResource(R.string.main_category_software_tester),
            stringResource(R.string.main_category_fullstack),
        ),
        questionsCount = 30,
        isFree = false,
    )
    return MainScreenState.Content.Collections(
        status = SectionStatus.CONTENT,
        items = listOf(item, item.copy(id = 2)),
    )
}
