package ru.yeahub.main.presentation.intents

sealed interface MainScreenEvent {
    data object Todo : MainScreenEvent
}
