package ru.yeahub.main.presentation.intents

sealed interface MainScreenEvent {

    data object RetryQuestions : MainScreenEvent

    data object RetryCollections : MainScreenEvent

    data object Todo : MainScreenEvent
}