package com.mycompany.challenge.challengeweatherapp.data.remote

import com.mycompany.challenge.challengeweatherapp.data.remote.response.GetCoordinatesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApiService {
    @GET("v1/search")
    suspend fun getLocations(@Query("name") name: String): GetCoordinatesResponse
}
