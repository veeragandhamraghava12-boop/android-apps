package com.example.weatherapp.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.weatherapp.model.WeatherResponse

interface WeatherService {
    //83bdf7ff1ad1ae0ea5f1cc16602f8618
    companion object {
        const val DEFAULT_UNITS = "metric" // Default to Celsius
    }

    // Fetch weather by city name
    @GET("weather")
    suspend fun getWeatherByCity(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = DEFAULT_UNITS
    ): Response<WeatherResponse>

    // Fetch weather by geographic coordinates (latitude and longitude)
    @GET("weather")
    suspend fun getWeatherByCoordinates(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String = DEFAULT_UNITS
    ): Response<WeatherResponse>
}
