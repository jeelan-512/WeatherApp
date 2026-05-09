package com.practice.weatherapp.data.remote.dto

import com.google.gson.annotations.SerializedName

// DTOs mirror exact JSON from Open-Meteo.
// ONLY used in Data layer — never passed to Domain or UI.
// This protects domain logic from API schema changes.
data class WeatherResponseDto(
    @SerializedName("latitude")        val latitude: Double,
    @SerializedName("longitude")       val longitude: Double,
    @SerializedName("current_weather") val currentWeather: CurrentWeatherDto
)

data class CurrentWeatherDto(
    @SerializedName("temperature")  val temperature: Double,
    @SerializedName("windspeed")    val windspeed: Double,
    @SerializedName("weathercode")  val weathercode: Int,
    @SerializedName("is_day")       val isDay: Int,
    @SerializedName("time")         val time: String
)