package ru.yeahub.authentication.impl.forgotpassword.presentation.model

sealed interface ForgotPasswordError {
    data object Network : ForgotPasswordError
    data object Server : ForgotPasswordError
    data object Unknown : ForgotPasswordError
}