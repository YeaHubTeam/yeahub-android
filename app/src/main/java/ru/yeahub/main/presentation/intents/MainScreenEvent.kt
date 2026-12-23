package ru.yeahub.main.presentation.intents

sealed interface MainScreenEvent {

    data object Refresh : MainScreenEvent

    data object RetryTrainer : MainScreenEvent

    data object RetryQuestions : MainScreenEvent

    data object RetryCollections : MainScreenEvent

    data object RetryStatistics : MainScreenEvent

    data object RetryHistory : MainScreenEvent

    data object Todo : MainScreenEvent
}