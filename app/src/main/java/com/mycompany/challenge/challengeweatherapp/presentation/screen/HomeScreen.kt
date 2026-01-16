package com.mycompany.challenge.challengeweatherapp.presentation.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mycompany.challenge.challengeweatherapp.R
import com.mycompany.challenge.challengeweatherapp.presentation.screen.components.CityInput
import com.mycompany.challenge.challengeweatherapp.presentation.screen.components.ErrorMessage
import com.mycompany.challenge.challengeweatherapp.presentation.screen.components.RecentlyWeather
import com.mycompany.challenge.challengeweatherapp.presentation.viewmodel.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreenContent(state = state, onSearchClick = viewModel::onCityChanged)
}

@Composable
fun HomeScreenContent(
    state: HomeUiState, onSearchClick: (String) -> Unit, modifier: Modifier = Modifier
) {
    var city by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineSmall
        )

        CityInput(
            value = city,
            isLoading = state.isLoading,
            onValueChange = {
                city = it
                onSearchClick(city)
            }
        )

        AnimatedVisibility(
            visible = state.error != null
        ) {
            state.error?.let {
                ErrorMessage(it)
            }
        }

        RecentlyWeather(state)
    }
}
