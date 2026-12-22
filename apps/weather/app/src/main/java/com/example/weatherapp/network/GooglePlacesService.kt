package com.example.weatherapp.network

import com.example.weatherapp.model.GooglePlacesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

// Interface for Google Places API
interface GooglePlacesService {

    @GET("maps/api/place/autocomplete/json")
    suspend fun getCitySuggestions(
        @Query("input") input: String,          // The user input for city name
        @Query("types") types: String = "(cities)",  // Filter for city results only
        @Query("key") apiKey: String,           // Google Places API key
        @Query("language") language: String = "en",  // Optional: Language parameter for results
        @Query("limit") limit: Int = 5               // Optional: Limit the number of suggestions
    ): Response<GooglePlacesResponse>
}
