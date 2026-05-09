package com.practice.weatherapp.data.repositoryImpl

import com.practice.weatherapp.data.mapper.WeatherMapper
import com.practice.weatherapp.data.remote.api.WeatherApi
import com.practice.weatherapp.domain.model.Weather
import com.practice.weatherapp.domain.repository.WeatherRepository
import com.practice.weatherapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val mapper: WeatherMapper
) : WeatherRepository {

    override fun getWeather(
        lat: Double, lon: Double
    ): Flow<Resource<Weather>> = flow {

        // 1. Emit Loading → UI shows CircularProgressIndicator
        emit(Resource.Loading)

        try {
            // 2. API call — Retrofit handles IO thread internally
            val dto = api.getWeather(lat, lon)

            // 3. Map DTO → domain model → emit Success
            emit(Resource.Success(mapper.mapToDomain(dto)))
        } catch (e: Exception) {
            // 4. Network/parse error → emit Error
            emit(Resource.Error(
                e.localizedMessage ?: "An unexpected error occurred"
            ))
        }
    }
    // flow {} = COLD stream — only runs when collected.
    // Each new collect call starts a fresh emission.
}