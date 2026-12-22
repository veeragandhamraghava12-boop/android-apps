package com.example.weatherapp.model

// Root response object from Google Places Autocomplete API
data class GooglePlacesResponse(
    val predictions: List<Prediction>,
    val status: String
)

// Individual prediction (autocomplete suggestion)
data class Prediction(
    val description: String,
    val place_id: String,
    val structured_formatting: StructuredFormatting
)

// Structured formatting for the prediction
data class StructuredFormatting(
    val main_text: String,
    val secondary_text: String
)
