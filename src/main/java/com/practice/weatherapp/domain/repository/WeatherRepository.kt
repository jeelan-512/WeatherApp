package com.practice.weatherapp.domain.repository

import com.practice.weatherapp.domain.model.Weather
import com.practice.weatherapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

// Interface in Domain, implementation in Data = Dependency Inversion.
// Flow<Resource<T>> = reactive stream: Loading → Success/Error
interface WeatherRepository {
    fun getWeather(lat: Double, lon: Double): Flow<Resource<Weather>>
}