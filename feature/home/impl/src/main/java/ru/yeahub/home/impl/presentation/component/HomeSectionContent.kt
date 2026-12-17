package ru.yeahub.home.impl.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.yeahub.core_ui.theme.Theme
import ru.yeahub.core_ui.theme.YeaHubTheme
import ru.yeahub.home.impl.presentation.demo.HomeDemoData
import ru.yeahub.home.impl.presentation.screen.QuestionsCard
import ru.yeahub.home.impl.presentation.state.SectionState

@Composable
fun <T> HomeSectionContent(
    state: SectionState<T>,
    onRetry: () -> Unit,
    content: @Composable (T) -> Unit,
) {
    when (state) {
        is SectionState.Loading -> {
            HomeSectionLoading()
        }

        is SectionState.Error -> {
            HomeSectionError(onRetry = onRetry)
        }

        is SectionState.Content -> {
            content(state.data)
        }
    }
}

@Composable
private fun HomeSectionLoading() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(32.dp),
            color = Theme.colors.purple700,
        )
    }
}

@Composable
private fun HomeSectionError(
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Не удалось загрузить данные",
            color = Theme.colors.black500,
        )

        TextButton(
            onClick = onRetry,
        ) {
            Text(
                text = "Повторить",
                color = Theme.colors.purple700,
            )
        }
    }
}

@Preview(name = "Загрузка, ошибка и данные", widthDp = 390, showBackground = true)
@Composable
internal fun HomeSectionContentPreview() {
    YeaHubTheme {
        Column(
            modifier = Modifier
                .background(Theme.colors.black10)
                .padding(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            val states = listOf(SectionState.Loading, SectionState.Error, HomeDemoData.content.questions)
            states.forEach { state ->
                HomeSectionContent(state = state, onRetry = {}) { questions ->
                    QuestionsCard(questions = questions)
                }
            }
        }
    }
}
