package com.mycompany.challenge.challengeweatherapp.data.mapper

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiError

fun ApiError.errorMessage() = when (this) {
    ApiError.Network -> "No internet connection"
    ApiError.Timeout -> "Request timed out"
    ApiError.Unknown -> "Something went wrong"
    ApiError.NotFound -> "no results found"
}
