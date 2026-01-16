package com.mycompany.challenge.challengeweatherapp.data.mapper

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiError
import java.io.IOException
import java.net.SocketTimeoutException

fun Throwable.mapThrowable(): ApiError = when (this) {
    is SocketTimeoutException -> ApiError.Timeout
    is IOException -> ApiError.Network
    else -> ApiError.Unknown
}
