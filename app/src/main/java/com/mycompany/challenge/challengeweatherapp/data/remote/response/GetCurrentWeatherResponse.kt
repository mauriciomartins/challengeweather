package com.mycompany.challenge.challengeweatherapp.data.remote.response

import com.google.gson.annotations.SerializedName
import com.mycompany.challenge.challengeweatherapp.data.dto.WeatherDto

data class GetCurrentWeatherResponse(
    @SerializedName("current_weather")
    val weather: WeatherDto?
)