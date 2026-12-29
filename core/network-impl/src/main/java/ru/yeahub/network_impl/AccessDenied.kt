package ru.yeahub.network_impl

import retrofit2.HttpException
import java.net.HttpURLConnection

fun Throwable.isAccessDenied(): Boolean =
    this is HttpException &&
        (code() == HttpURLConnection.HTTP_UNAUTHORIZED || code() == HttpURLConnection.HTTP_FORBIDDEN)
