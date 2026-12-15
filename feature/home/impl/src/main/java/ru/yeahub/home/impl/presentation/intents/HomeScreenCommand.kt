package ru.yeahub.home.impl.presentation.intents

sealed interface HomeScreenCommand {

    data object NavigateToProfile : HomeScreenCommand

    data object NavigateToTraining : HomeScreenCommand

    data object NavigateToInterview : HomeScreenCommand

    data object NavigateToQuestions : HomeScreenCommand

    data object NavigateToInterviewHistory : HomeScreenCommand

    data object NavigateToCollections : HomeScreenCommand
}