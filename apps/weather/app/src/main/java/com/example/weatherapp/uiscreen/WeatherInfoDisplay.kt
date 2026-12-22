package com.example.weatherapp.uiscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberImagePainter
import com.example.weatherapp.model.Main
import com.example.weatherapp.model.WeatherInfo
import com.example.weatherapp.model.WeatherResponse
import com.example.weatherapp.model.Wind
import java.util.Locale

@Composable
fun WeatherInfoDisplay(weather: WeatherResponse) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        // Centering the content inside the Box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center // Ensures the Column is centered within the Box
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Weather in ${weather.name}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Image(
                    painter = rememberImagePainter("https://openweathermap.org/img/w/${weather.weather[0].icon}.png"),
                    contentDescription = "Weather Icon",
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "${weather.main.temp}°C",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = weather.weather[0].description.replaceFirstChar {
                        it.titlecase(Locale.getDefault())
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Humidity: ${weather.main.humidity}%",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Wind Speed: ${weather.wind.speed} m/s",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewWeatherInfoDisplay() {
    val mockWeather = WeatherResponse(
        name = "New York",
        main = Main(temp = 22.0f, humidity = 60),
        weather = listOf(WeatherInfo(description = "Clear Sky", icon = "01d")),
        wind = Wind(speed = 5.0f)
    )
    WeatherInfoDisplay(weather = mockWeather)
}
