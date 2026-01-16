package com.mycompany.challenge.challengeweatherapp.data.remote

import com.mycompany.challenge.challengeweatherapp.data.remote.response.GetCurrentWeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("v1/forecast")
    suspend fun getCurrentWeather(
        @Query("latitude") latitude: String,
        @Query("longitude") longitude: String,
        @Query("current_weather") currentWeather: Boolean
        ): GetCurrentWeatherResponse
}
