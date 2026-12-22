package com.example.weatherapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object GooglePlacesRetrofitInstance {

    // Base URL for Google Places API
    private const val GOOGLE_PLACES_BASE_URL = "https://maps.googleapis.com/"

    // Create a Retrofit instance for Google Places API
    val api: GooglePlacesService by lazy {
        Retrofit.Builder()
            .baseUrl(GOOGLE_PLACES_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GooglePlacesService::class.java)
    }
}
