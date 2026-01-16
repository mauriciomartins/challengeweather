package com.mycompany.challenge.challengeweatherapp.domain.usecase.impl

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate
import com.mycompany.challenge.challengeweatherapp.domain.repository.WeatherRepository
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCoordinatesUseCase
import javax.inject.Inject

class GetCoordinatesUseCaseImpl @Inject constructor(
    private val repository: WeatherRepository,
) : GetCoordinatesUseCase {
    override suspend fun invoke(city: String): ApiResult<Coordinate> {
        return repository.getCoordinates(city = city)
    }
}
