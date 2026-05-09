package com.practice.weatherapp.domain.usecase

import com.practice.weatherapp.domain.model.Weather
import com.practice.weatherapp.domain.repository.WeatherRepository
import com.practice.weatherapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository // interface, NOT impl
) {
    operator fun invoke(lat: Double, lon: Double): Flow<Resource<Weather>> {
        require(lat in -90.0..90.0)   { "Latitude must be -90 to 90" }
        require(lon in -180.0..180.0) { "Longitude must be -180 to 180" }
        return repository.getWeather(lat, lon)
    }
}