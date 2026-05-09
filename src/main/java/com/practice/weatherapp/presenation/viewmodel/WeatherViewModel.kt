package com.practice.weatherapp.presenation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practice.weatherapp.domain.usecase.GetWeatherUseCase
import com.practice.weatherapp.domain.utils.Resource
import com.practice.weatherapp.presenation.state.WeatherUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    // Default coordinates (London) — replace with device location later
    private val defaultLat = 51.5074
    private val defaultLon = -0.1278

    init {
        loadWeather()
    }

    fun refresh() {
        loadWeather()
    }

    private fun loadWeather() {
        viewModelScope.launch {
            getWeatherUseCase(defaultLat, defaultLon).collect { result ->
                _uiState.value = when (result) {
                    is Resource.Loading -> WeatherUiState(isLoading = true)
                    is Resource.Success -> WeatherUiState(weather = result.data)
                    is Resource.Error   -> WeatherUiState(error = result.message)
                }
            }
        }
    }
}