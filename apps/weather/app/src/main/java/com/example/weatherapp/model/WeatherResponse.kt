package com.example.weatherapp.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name")
    val name: String,               // City name

    @SerializedName("main")
    val main: Main,                 // Main weather details (temp, humidity)

    @SerializedName("weather")
    val weather: List<WeatherInfo>, // List of weather conditions (usually the first one is relevant)

    @SerializedName("wind")
    val wind: Wind                  // Wind speed
)

data class Main(
    @SerializedName("temp")
    val temp: Float,                // Temperature in Celsius

    @SerializedName("humidity")
    val humidity: Int               // Humidity percentage
)

data class WeatherInfo(
    @SerializedName("description")
    val description: String,        // Description of the weather (e.g., "Clear Sky")

    @SerializedName("icon")
    val icon: String                // Weather icon code (e.g., "01d")
)

data class Wind(
    @SerializedName("speed")
    val speed: Float                // Wind speed in m/s
)
