package com.mycompany.challenge.challengeweatherapp.data.mapper

import com.mycompany.challenge.challengeweatherapp.data.remote.response.GetCurrentWeatherResponse
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather

fun GetCurrentWeatherResponse?.toDomain(): Weather? {
    return this?.let {
        Weather(
            temperature = it.weather?.temperature.orEmpty(),
            weatherCode = it.weather?.weatherCode.orEmpty()
        )
    }
}
