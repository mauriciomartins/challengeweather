package com.mycompany.challenge.challengeweatherapp.domain.error

sealed class ApiError {
    data object Network : ApiError()
    data object Timeout : ApiError()
    data object Unknown : ApiError()
    data object NotFound : ApiError()
}
