package ru.yeahub.main.data.repository

import ru.yeahub.main.domain.exception.MainAccessDeniedException
import ru.yeahub.network_impl.isAccessDenied

@Suppress("TooGenericExceptionCaught")
internal suspend fun <T> personalRequest(request: suspend () -> T): T {
    return try {
        request()
    } catch (e: Exception) {
        if (e.isAccessDenied()) throw MainAccessDeniedException(e)
        throw e
    }
}
