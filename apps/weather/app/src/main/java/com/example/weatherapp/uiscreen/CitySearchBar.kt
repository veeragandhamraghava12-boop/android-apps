package com.example.weatherapp.uiscreen

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weatherapp.model.Prediction
import com.example.weatherapp.viewmodel.WeatherViewModel

const val LAST_SEARCHED_CITY_KEY = "last_searched_city"

@Composable
fun CitySearchBar(viewModel: WeatherViewModel, onCitySelected: (String) -> Unit) {
    var city by remember { mutableStateOf("") }
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("WeatherAppPrefs", Context.MODE_PRIVATE)

    val suggestions by viewModel.cities.observeAsState(emptyList()) // Observe city suggestions

    // Load the last searched city from SharedPreferences when the composable starts
    LaunchedEffect(Unit) {
        val lastSearchedCity = sharedPreferences.getString(LAST_SEARCHED_CITY_KEY, "")
        if (!lastSearchedCity.isNullOrEmpty()) {
            city = lastSearchedCity
            onCitySelected(lastSearchedCity) // Automatically fetch weather for the last city
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Search input field
        OutlinedTextField(
            value = city,
            onValueChange = { newValue ->
                city = newValue
                viewModel.fetchCitySuggestions(newValue) // Fetch suggestions dynamically as user types
            },
            label = { Text("Enter City or Zip Code") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Search button
        Button(
            onClick = {
                onCitySelected(city.trim())
                sharedPreferences.edit().putString(LAST_SEARCHED_CITY_KEY, city.trim()).apply() // Save selected city
            },
            enabled = city.trim().isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        // Display city suggestions dynamically
        if (suggestions.isNotEmpty()) {
            SuggestionsList(suggestions = suggestions, onCitySelected = { selectedCity ->
                city = selectedCity
                onCitySelected(selectedCity)
                viewModel.clearSuggestions()  // Clear suggestions after selection
            })
        }
    }
}

@Composable
fun SuggestionsList(suggestions: List<Prediction>, onCitySelected: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
    ) {
        items(suggestions) { prediction ->
            CitySuggestionItem(
                cityName = prediction.description,
                onClick = { onCitySelected(prediction.description) }
            )
        }
    }
}

@Composable
fun CitySuggestionItem(cityName: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Text(
            text = cityName,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCitySearchBar() {
    // Preview function to visualize the CitySearchBar composable in the editor
    CitySearchBar(viewModel = WeatherViewModel(), onCitySelected = {})
}
