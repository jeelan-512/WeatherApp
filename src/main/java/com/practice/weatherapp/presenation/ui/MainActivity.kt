package com.practice.weatherapp.presenation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.practice.weatherapp.ui.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint

// @AndroidEntryPoint — enables Hilt injection
// ComponentActivity — modern base class (not AppCompatActivity)
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // full-screen experience
        setContent {
            // setContent replaces setContentView(R.layout.xxx)
            // Everything inside this lambda is Composable
            WeatherAppTheme() {
                WeatherScreen()
            }
        }
    }
    // That's it. No binding, no observers, no XML inflation.
}