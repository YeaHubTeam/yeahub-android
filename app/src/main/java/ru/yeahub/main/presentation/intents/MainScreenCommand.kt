package ru.yeahub.main.presentation.intents

sealed interface MainScreenCommand {
    data object Todo : MainScreenCommand
}
