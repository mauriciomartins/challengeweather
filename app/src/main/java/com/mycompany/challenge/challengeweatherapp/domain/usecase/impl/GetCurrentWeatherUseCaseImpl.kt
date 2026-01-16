package com.mycompany.challenge.challengeweatherapp.domain.usecase.impl

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather
import com.mycompany.challenge.challengeweatherapp.domain.repository.WeatherRepository
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCurrentWeatherUseCase
import javax.inject.Inject

class GetCurrentWeatherUseCaseImpl @Inject constructor(
    private val repository: WeatherRepository,
) : GetCurrentWeatherUseCase {

    override suspend fun invoke(
        latitude: String,
        longitude: String,
        currentWeather: Boolean
    ): ApiResult<Weather> {
        return repository.getCurrentWeather(latitude, longitude,currentWeather)
    }
}
