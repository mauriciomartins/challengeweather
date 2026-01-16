package com.mycompany.challenge.challengeweatherapp.presentation.screen

import com.mycompany.challenge.challengeweatherapp.domain.model.Coordinate
import com.mycompany.challenge.challengeweatherapp.domain.model.Weather

data class HomeUiState(
    val isLoading: Boolean = false,
    val location:Coordinate = Coordinate(),
    val weather: Weather = Weather(),
    val error: String? = null
)