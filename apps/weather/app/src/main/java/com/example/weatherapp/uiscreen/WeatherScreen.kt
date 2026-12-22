package com.example.weatherapp.uiscreen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.viewmodel.WeatherViewModel
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    // Observe weather state, error messages, and loading state
    val weatherState by viewModel.weather.observeAsState()
    val errorMessage by viewModel.errorMessage.observeAsState()
    var isLoading by remember { mutableStateOf(false) }

    // Main Column for WeatherScreen layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        // Screen Header displaying greeting and time
        ScreenHeader()

        Spacer(modifier = Modifier.height(16.dp))

        // City search bar for input
        CitySearchBar(viewModel = viewModel) { cityName ->
            isLoading = true
            viewModel.fetchWeather(cityName)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display the loading indicator while fetching data
        if (isLoading && weatherState == null) {
            CircularProgressIndicator(
                modifier = Modifier.size(48.dp),
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Error message when API call fails or invalid city is entered
        errorMessage?.let {
            ErrorMessage(error = it)
            isLoading = false
        }

        // Display weather information if available
        weatherState?.let { weather ->
            isLoading = false
            WeatherInfoDisplay(weather)
        } ?: if (errorMessage == null && !isLoading) {
            PromptMessage(message = "Enter a city to see the weather")
        } else {

        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScreenHeader() {
    // Get the current greeting and time
    val greeting = remember { getCurrentGreeting() }
    val currentTime = remember { getCurrentTime() }

    // Display the greeting and time in the header
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = greeting,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = currentTime,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Composable
fun ErrorMessage(error: String) {
    Text(
        text = error,
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(8.dp)
    )
}

@Composable
fun PromptMessage(message: String) {
    Text(
        text = message,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    WeatherScreen()
}

// Utility functions to get current greeting and time
@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentGreeting(): String {
    val currentHour = LocalTime.now().hour
    return when (currentHour) {
        in 0..11 -> "Good Morning"
        in 12..17 -> "Good Afternoon"
        else -> "Good Evening"
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentTime(): String {
    val current = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("hh:mm a") // Example: 08:30 AM
    return current.format(formatter)
}
