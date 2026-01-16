package com.mycompany.challenge.challengeweatherapp.di

import com.mycompany.challenge.challengeweatherapp.data.remote.GeocodingApiService
import com.mycompany.challenge.challengeweatherapp.data.remote.WeatherApiService
import com.mycompany.challenge.challengeweatherapp.data.repository.WeatherRepositoryImpl
import com.mycompany.challenge.challengeweatherapp.domain.repository.WeatherRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideItemRepository(
        geoCodingApiService: GeocodingApiService,
        weatherApiService: WeatherApiService,
        ): WeatherRepository = WeatherRepositoryImpl(geoCodingApiService, weatherApiService)
}