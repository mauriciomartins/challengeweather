package com.mycompany.challenge.challengeweatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mycompany.challenge.challengeweatherapp.data.mapper.errorMessage
import com.mycompany.challenge.challengeweatherapp.domain.error.ApiResult
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCoordinatesUseCase
import com.mycompany.challenge.challengeweatherapp.domain.usecase.GetCurrentWeatherUseCase
import com.mycompany.challenge.challengeweatherapp.presentation.screen.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCoordinatesUseCase: GetCoordinatesUseCase,
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()


    private val cityQuery = MutableStateFlow("")

    init {
        observeCitySearch()
    }

    fun onCityChanged(city: String) {
        cityQuery.value = city
    }

    private fun observeCitySearch() {
        viewModelScope.launch {
            cityQuery
                .debounce(500)
                .filter { it.length >= 2 }
                .distinctUntilChanged()
                .collect { city ->
                    searchCurrentWeather(city)
                }
        }
    }

    private suspend fun searchCurrentWeather(city: String) {

            _state.update { it.copy(isLoading = true, error = null) }

            when (val result = getCoordinatesUseCase(city)) {
                is ApiResult.Success -> {
                    val location = result.data
                    when (val weather = getCurrentWeatherUseCase(location.latitude,location.longitude,true)) {
                        is ApiResult.Success -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    location =  result.data,
                                    weather = weather.data,
                                    error = null
                                )
                            }
                        }

                        is ApiResult.Error -> {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    error = weather.error.errorMessage())
                            }
                        }
                    }
                }

                is ApiResult.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.error.errorMessage())
                    }
                }
            }
    }
}
