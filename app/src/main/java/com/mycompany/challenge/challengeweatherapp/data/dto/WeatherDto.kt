package com.mycompany.challenge.challengeweatherapp.data.dto

import com.google.gson.annotations.SerializedName

data class WeatherDto(
    val temperature: String?,
    @SerializedName("weathercode")
    val weatherCode: String?
)
