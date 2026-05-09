package com.practice.weatherapp.domain.utils

// Sealed class = compiler knows ALL possible states.
// The UI does "when (resource)" and Kotlin forces exhaustive handling.
// 'out T' = covariant: Resource<Weather> is a subtype of Resource<Any>
sealed class Resource<out T> {
    data object Loading                    : Resource<Nothing>()
    data class Success<T>(val data: T)    : Resource<T>()
    data class Error(val message: String)  : Resource<Nothing>()
}