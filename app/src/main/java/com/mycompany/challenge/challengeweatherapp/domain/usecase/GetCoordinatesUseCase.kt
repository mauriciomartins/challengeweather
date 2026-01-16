package com.mycompany.challenge.challengeweatherapp.domain.usecase

import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate

interface GetCoordinatesUseCase {
    suspend operator fun invoke(city: String): ApiResult<Coordinate>
}
