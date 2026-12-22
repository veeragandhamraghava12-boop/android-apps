package com.example.weatherapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.model.Prediction
import com.example.weatherapp.model.WeatherResponse
import com.example.weatherapp.network.GooglePlacesRetrofitInstance
import com.example.weatherapp.network.RetrofitInstance
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    // LiveData for city suggestions
    private val _cities = MutableLiveData<List<Prediction>>()
    val cities: LiveData<List<Prediction>> = _cities

    // LiveData for weather data
    private val _weather = MutableLiveData<WeatherResponse?>()
    val weather: LiveData<WeatherResponse?> = _weather

    // LiveData for error messages
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    // API keys come from local.properties at build time
    private val googleApiKey = BuildConfig.GOOGLE_PLACES_API_KEY // Google Places API Key
    private val weatherApiKey = BuildConfig.WEATHER_API_KEY // Weather API Key

    // Fetch suggestions based on user input (using Google Places API)
    fun fetchCitySuggestions(query: String) {
        viewModelScope.launch {
            try {
                val response = GooglePlacesRetrofitInstance.api.getCitySuggestions(
                    input = query,
                    apiKey = googleApiKey
                )
                if (response.isSuccessful) {
                    _cities.value = response.body()?.predictions ?: emptyList()
                } else {
                    _cities.value = emptyList()
                }
            } catch (e: Exception) {
                _cities.value = emptyList()
            }
        }
    }

    // Fetch weather by city name or zip code (using Weather API)
    fun fetchWeather(cityOrZip: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getWeatherByCity(cityOrZip, weatherApiKey)
                if (response.isSuccessful && response.body() != null) {
                    _weather.value = response.body()
                    clearError()  // Clear any previous error
                } else {
                    _weather.value = null
                    handleApiError(response.message())
                }
            } catch (e: Exception) {
                _weather.value = null
                handleNetworkError(e.message)
            }
        }
    }

    // Fetch weather by coordinates (latitude and longitude) (using Weather API)
    fun fetchWeatherByCoordinates(lat: Double, lon: Double) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getWeatherByCoordinates(lat, lon, weatherApiKey)
                if (response.isSuccessful && response.body() != null) {
                    _weather.value = response.body()
                    clearError()  // Clear any previous error
                } else {
                    _weather.value = null
                    handleApiError(response.message())
                }
            } catch (e: Exception) {
                _weather.value = null
                handleNetworkError(e.message)
            }
        }
    }

    // Handle API-specific errors
    private fun handleApiError(apiMessage: String) {
        _errorMessage.value = when (apiMessage.lowercase()) {
            "city not found" -> "City or zip code not found. Please check your input."
            else -> "Error: $apiMessage"
        }
    }

    // Handle network-related errors
    private fun handleNetworkError(networkMessage: String?) {
        _errorMessage.value = "Network Error: ${networkMessage ?: "Unknown error occurred."}"
    }

    // Clear error messages
    private fun clearError() {
        _errorMessage.value = null
    }

    // Clear weather data and error messages
    fun clearWeather() {
        _weather.value = null
        clearError()
    }
    // Add this method in WeatherViewModel
    fun clearSuggestions() {
        _cities.value = emptyList()
    }

}
