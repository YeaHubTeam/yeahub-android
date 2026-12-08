package ru.yeahub.authentication.impl.forgotpassword.domain.model

class ForgotPasswordException(
    val type: Type,
    val httpCode: Int? = null,
    cause: Throwable? = null
) : Exception(cause) {

    enum class Type {
        NETWORK,
        SERVER,
        UNKNOWN
    }
}