package ru.yeahub.home.impl.presentation.state


sealed interface SectionState<out T> {

    data object Loading : SectionState<Nothing>

    data class Content<T>(
        val data: T
    ) : SectionState<T>

    data object Error : SectionState<Nothing>
}