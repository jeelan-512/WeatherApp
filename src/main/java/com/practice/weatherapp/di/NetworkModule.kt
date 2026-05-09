package com.practice.weatherapp.di;


import com.practice.weatherapp.data.remote.api.WeatherApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // lives for entire app
object NetworkModule {

private const val BASE_URL = "https://api.open-meteo.com/"

@Provides @Singleton
fun provideLoggingInterceptor(): HttpLoggingInterceptor =
HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}

@Provides @Singleton
fun provideOkHttpClient(
        logging: HttpLoggingInterceptor // Hilt auto-injects this
): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

@Provides @Singleton
fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
        .build()

@Provides @Singleton
fun provideWeatherApi(retrofit: Retrofit): WeatherApi =
        retrofit.create(WeatherApi::class.java) // Proxy pattern
}

