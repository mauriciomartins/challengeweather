package com.mycompany.challenge.challengeweatherapp.data.repository

import com.mycompany.challenge.challengeweatherapp.data.mapper.mapThrowable
import com.mycompany.challenge.challengeweatherapp.data.mapper.toDomain
import com.mycompany.challenge.challengeweatherapp.data.remote.GeocodingApiService
import com.mycompany.challenge.challengeweatherapp.data.remote.WeatherApiService
import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate
import com.mycompany.challenge.challengeweatherapp.domain.repository.WeatherRepository
import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather
import com.mycompany.challenge.challengeweatherapp.domain.error.ApiError

class WeatherRepositoryImpl(
    private val geocodingApiService: GeocodingApiService,
    private val weatherApiService: WeatherApiService
) : WeatherRepository {

    override suspend fun getCoordinates(city: String): ApiResult<Coordinate> {
        return runCatching {
            geocodingApiService.getLocations(city)
        }.fold(
            onSuccess = { response ->
                response.toDomain()?.let {
                    ApiResult.Success(it)
                }?: run {
                    ApiResult.Error(ApiError.NotFound)
                }
            },
            onFailure = {
                ApiResult.Error(it.mapThrowable())
            }
        )
    }

    override suspend fun getCurrentWeather(
        latitude: String,
        longitude: String,
        currentWeather: Boolean
    ): ApiResult<Weather> {
        return runCatching {
            weatherApiService.getCurrentWeather(latitude,longitude,currentWeather)
        }.fold(
            onSuccess = { response ->
                response.toDomain()?.let {
                    ApiResult.Success(it)
                }?: run {
                    ApiResult.Error(ApiError.NotFound)
                }
            },
            onFailure = {
                ApiResult.Error(it.mapThrowable())
            }
        )
    }

}
