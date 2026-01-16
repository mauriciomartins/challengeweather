package com.mycompany.challenge.challengeweatherapp.domain.repository

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather

interface WeatherRepository {
    suspend fun getCoordinates(city: String): ApiResult<Coordinate>
    suspend fun getCurrentWeather(latitude: String,
                                  longitude: String,
                                   currentWeather: Boolean
    ): ApiResult<Weather>

}
