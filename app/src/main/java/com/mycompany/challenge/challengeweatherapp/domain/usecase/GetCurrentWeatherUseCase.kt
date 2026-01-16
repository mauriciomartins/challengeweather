package com.mycompany.challenge.challengeweatherapp.domain.usecase

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather

interface GetCurrentWeatherUseCase {
    suspend operator fun invoke(latitude: String,
                                longitude: String,
                                currentWeather: Boolean): ApiResult<Weather>
}
