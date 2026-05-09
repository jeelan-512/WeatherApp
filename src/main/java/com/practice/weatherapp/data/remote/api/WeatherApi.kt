package com.practice.weatherapp.data.remote.api

import com.practice.weatherapp.data.remote.dto.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

// Retrofit generates the HTTP implementation at runtime (Proxy pattern).
// suspend fun = native coroutine support, no callback hell.
interface WeatherApi {

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude")        lat: Double,
        @Query("longitude")       lon: Double,
        @Query("current_weather") currentWeather: Boolean = true
    ): WeatherResponseDto
}