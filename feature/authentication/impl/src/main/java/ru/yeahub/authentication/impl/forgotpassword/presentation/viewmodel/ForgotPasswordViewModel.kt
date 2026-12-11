package ru.yeahub.authentication.impl.forgotpassword.presentation.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.yeahub.authentication.impl.forgotpassword.domain.model.ForgotPasswordException
import ru.yeahub.authentication.impl.forgotpassword.domain.repository.ForgotPasswordRepositoryApi
import ru.yeahub.authentication.impl.forgotpassword.presentation.model.ForgotPasswordAction
import ru.yeahub.authentication.impl.forgotpassword.presentation.model.ForgotPasswordCommand
import ru.yeahub.authentication.impl.forgotpassword.presentation.model.ForgotPasswordError
import ru.yeahub.authentication.impl.forgotpassword.presentation.model.ForgotPasswordState

class ForgotPasswordViewModel(
    private val repository: ForgotPasswordRepositoryApi
) : ViewModel() {

    private val _state = MutableStateFlow(
        ForgotPasswordState(
            email = "",
            isSubmitEnabled = false,
            isSubmitting = false,
            isSuccessDialogVisible = false
        )
    )
    val state = _state.asStateFlow()

    private val _commands = MutableSharedFlow<ForgotPasswordCommand>()
    val commands = _commands.asSharedFlow()

    fun onAction(action: ForgotPasswordAction) {
        when (action) {
            is ForgotPasswordAction.OnEmailChanged -> {
                _state.update {
                    it.copy(
                        email = action.email,
                        isSubmitEnabled = isEmailValid(action.email)
                    )
                }
            }

            ForgotPasswordAction.OnButtonClick -> {
                sendResetPassword()
            }

            ForgotPasswordAction.OnBackToAuthClick -> {
                viewModelScope.launch {
                    _commands.emit(ForgotPasswordCommand.NavigateToSignIn)
                }
            }

            ForgotPasswordAction.OnReSendEmailClick -> {
                _state.update {
                    it.copy(isSuccessDialogVisible = false)
                }
            }
        }
    }

    private fun sendResetPassword() {
        if (_state.value.isSubmitting || !_state.value.isSubmitEnabled) {
            return
        }

        _state.update {
            it.copy(
                isSubmitting = true,
                isSuccessDialogVisible = false
            )
        }

        viewModelScope.launch {
            try {
                repository.resetPassword(_state.value.email)

                _state.update {
                    it.copy(isSuccessDialogVisible = true)
                }
            } catch (e: ForgotPasswordException) {
                val error = when (e.type) {
                    ForgotPasswordException.Type.NETWORK -> {
                        ForgotPasswordError.Network
                    }

                    ForgotPasswordException.Type.SERVER -> {
                        ForgotPasswordError.Server
                    }

                    ForgotPasswordException.Type.UNKNOWN -> {
                        ForgotPasswordError.Unknown
                    }
                }

                showError(error)
            } finally {
                _state.update {
                    it.copy(isSubmitting = false)
                }
            }
        }
    }

    private suspend fun showError(error: ForgotPasswordError) {
        _commands.emit(
            ForgotPasswordCommand.ShowError(error)
        )
    }

    fun isEmailValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}