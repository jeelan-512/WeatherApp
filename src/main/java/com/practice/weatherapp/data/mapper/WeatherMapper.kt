package com.practice.weatherapp.data.mapper

import com.practice.weatherapp.data.remote.dto.WeatherResponseDto
import com.practice.weatherapp.domain.model.Weather
import javax.inject.Inject

// SOLID — S: single job — convert DTO to domain model.
// @Inject constructor lets Hilt create this automatically.
class WeatherMapper @Inject constructor() {

    fun mapToDomain(dto: WeatherResponseDto): Weather =
        Weather(
            temperature = dto.currentWeather.temperature,
            windspeed   = dto.currentWeather.windspeed,
            condition   = describeCode(dto.currentWeather.weathercode),
            isDay       = dto.currentWeather.isDay == 1,
            time        = dto.currentWeather.time,
            latitude    = dto.latitude,
            longitude   = dto.longitude
        )

    private fun describeCode(code: Int): String = when (code) {
        0          -> "Clear sky"
        1, 2, 3    -> "Partly cloudy"
        45, 48     -> "Foggy"
        51, 53, 55 -> "Drizzle"
        61, 63, 65 -> "Rain"
        71, 73, 75 -> "Snow"
        95         -> "Thunderstorm"
        else       -> "Unknown"
    }
}