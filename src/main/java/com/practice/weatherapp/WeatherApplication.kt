package com.practice.weatherapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// @HiltAndroidApp triggers Hilt code generation.
// Add to AndroidManifest.xml: android:name=".WeatherApplication"
@HiltAndroidApp
class WeatherApplication : Application()