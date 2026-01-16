package com.mycompany.challenge.challengeweatherapp.di

import com.mycompany.challenge.challengeweatherapp.domain.repository.WeatherRepository
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCoordinatesUseCase
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.mycompany.challenge.challengeweatherapp.domain.usecase.impl.GetCoordinatesUseCaseImpl
import com.mycompany.challenge.challengeweatherapp.domain.usecase.impl.GetCurrentWeatherUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetCoordinatesUseCase(
        repository: WeatherRepository,
    ): GetCoordinatesUseCase = GetCoordinatesUseCaseImpl(repository)

    @Provides
    @Singleton
    fun provideGetCurrentWeatherUseCase(
        repository: WeatherRepository,
    ): GetCurrentWeatherUseCase = GetCurrentWeatherUseCaseImpl(repository)
}