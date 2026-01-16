package com.mycompany.challenge.challengeweatherapp.presentation.screen.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mycompany.challenge.challengeweatherapp.R
import com.mycompany.challenge.challengeweatherapp.presentation.screen.HomeUiState

@Composable
fun RecentlyWeather(state: HomeUiState) {
    Card {
        Column(Modifier.padding(16.dp).fillMaxWidth()) {
            Text(
                text = stringResource(R.string.recently_weather_description),
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = stringResource(R.string.name_description, state.location.name),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(R.string.temperature_description, state.weather.temperature),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(R.string.weather_description, state.weather.weatherCode),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
