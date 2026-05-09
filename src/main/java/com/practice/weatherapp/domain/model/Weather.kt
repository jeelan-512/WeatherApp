package com.practice.weatherapp.domain.model

// No @SerializedName, no @Composable, no Android imports.
// Swap Retrofit for GraphQL tomorrow — this file stays untouched.
data class Weather(
    val temperature: Double,
    val windspeed: Double,
    val condition: String,
    val isDay: Boolean,
    val time: String,
    val latitude: Double,
    val longitude: Double
)