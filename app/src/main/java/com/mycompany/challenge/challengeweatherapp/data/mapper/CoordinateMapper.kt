package com.mycompany.challenge.challengeweatherapp.data.mapper

import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate
import com.mycompany.challenge.challengeweatherapp.data.remote.response.GetCoordinatesResponse

fun GetCoordinatesResponse?.toDomain(): Coordinate? {
    return this?.results?.firstOrNull()?.let {
        Coordinate(
            name = it.name.orEmpty(),
            longitude = it.longitude.orEmpty(),
            latitude = it.latitude.orEmpty()
        )
    }
}
