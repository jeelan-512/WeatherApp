package com.practice.weatherapp.presenation.state

import com.practice.weatherapp.domain.model.Weather


// Single snapshot of the entire screen.
// Compose recomposes ONLY when this object changes.
data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather?  = null,
    val error: String?     = null
)
