package com.practice.weatherapp.di

import com.practice.weatherapp.data.repositoryImpl.WeatherRepositoryImpl
import com.practice.weatherapp.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// @Binds: "when someone asks for WeatherRepository,
//   give them WeatherRepositoryImpl"
// This IS Dependency Inversion — UseCase never sees the concrete class.
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindWeatherRepository(
        impl: WeatherRepositoryImpl
    ): WeatherRepository
}