package ru.yeahub.main.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.yeahub.main.presentation.intents.MainScreenCommand
import ru.yeahub.main.presentation.intents.MainScreenEvent
import ru.yeahub.main.presentation.mapper.MainScreenMapper
import ru.yeahub.main.presentation.state.MainScreenState

class MainScreenViewModel(
    mapper: MainScreenMapper,
) : ViewModel() {

    private val _screenState = MutableStateFlow(mapper.map())
    val screenState: StateFlow<MainScreenState> = _screenState.asStateFlow()

    private val _commands = MutableSharedFlow<MainScreenCommand>()
    val commands: SharedFlow<MainScreenCommand> = _commands.asSharedFlow()

    fun onEvent(event: MainScreenEvent) {
        when (event) {
            MainScreenEvent.Todo -> viewModelScope.launch {
                _commands.emit(MainScreenCommand.Todo)
            }
        }
    }
}
