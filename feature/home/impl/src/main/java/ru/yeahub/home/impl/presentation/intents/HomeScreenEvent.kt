package ru.yeahub.home.impl.presentation.intents

import ru.yeahub.home.impl.presentation.state.HomeSection

sealed interface HomeScreenEvent {

    data object OnProfileClick : HomeScreenEvent

    data object OnTrainingClick : HomeScreenEvent

    data object OnStartInterviewClick : HomeScreenEvent

    data object OnQuestionsClick : HomeScreenEvent

    data object OnInterviewHistoryClick : HomeScreenEvent

    data object OnCollectionsClick : HomeScreenEvent

    data class OnRetryClick(
        val section: HomeSection,
    ) : HomeScreenEvent
}