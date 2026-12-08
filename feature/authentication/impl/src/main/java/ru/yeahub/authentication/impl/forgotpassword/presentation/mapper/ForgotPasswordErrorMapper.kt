package ru.yeahub.authentication.impl.forgotpassword.presentation.mapper

import ru.yeahub.authentication.impl.R
import ru.yeahub.authentication.impl.forgotpassword.presentation.model.ForgotPasswordError
import ru.yeahub.core_utils.common.TextOrResource

class ForgotPasswordErrorMapper {

    fun map(error: ForgotPasswordError): TextOrResource {
        return when (error) {
            ForgotPasswordError.Network ->
                TextOrResource.Resource(R.string.forgot_password_network_error)

            ForgotPasswordError.Server ->
                TextOrResource.Resource(R.string.forgot_password_server_error)

            ForgotPasswordError.Unknown ->
                TextOrResource.Resource(R.string.forgot_password_unknown_error)
        }
    }
}