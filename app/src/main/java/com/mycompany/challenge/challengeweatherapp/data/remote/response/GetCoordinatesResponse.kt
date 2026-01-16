package com.mycompany.challenge.challengeweatherapp.data.remote.response

import com.mycompany.challenge.challengeweatherapp.data.dto.CoordinateDto

data class GetCoordinatesResponse(
    val results: List<CoordinateDto>
)