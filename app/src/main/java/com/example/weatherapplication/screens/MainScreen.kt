package com.example.weatherapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapplication.api.NetworkState
import com.example.weatherapplication.model.WeatherApiModel
import com.example.weatherapplication.viewModels.WeatherViewModels

@Composable
fun MainScreen(viewModel: WeatherViewModels) {

    val weather = viewModel.weatherM.collectAsState()
    val cityText = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize().background(color = Color(0xFF8E24AA))
            .background(Color(0xFF00ACC1))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Weather Application",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF0A3D62)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = cityText.value,
                onValueChange = { cityText.value = it },
                modifier = Modifier.weight(1f),
                label = { Text("Enter City Name") },
                singleLine = true
            )

            Spacer(modifier = Modifier.width(10.dp))

            IconButton(
                onClick = { viewModel.getcity(cityText.value) }
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color(0xFF0A3D62),
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(60.dp))

        when (val result = weather.value) {

            NetworkState.Empty -> {
                Text(
                    text = "Search city to get weather",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            }

            NetworkState.Loading -> {
                CircularProgressIndicator()
            }

            is NetworkState.error<*> -> {
                Text(
                    text = result.message.toString(),
                    color = Color.Red
                )
            }

            is NetworkState.success<*> -> {
                WeatherDetails(data = result.data as WeatherApiModel)
            }
        }
    }
}

@Composable
fun WeatherDetails(data: WeatherApiModel) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp).background(color=Color(0xFF8E24AA)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(7.dp).background(color=Color(0xFF8E24AA)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Color.Red
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${data.location.name}, ${data.location.country}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "${data.current.temp_c} °C",
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0A3D62)
            )

            Spacer(modifier = Modifier.height(10.dp))

            AsyncImage(
                model = "https:${data.current.condition.icon}".replace("64x64", "128x128"),
                contentDescription = "Weather Icon",
                modifier = Modifier.size(150.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = data.current.condition.text.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(25.dp))

            WeatherInfoRow("Humidity", data.current.humidity)
            WeatherInfoRow("Wind (kph)", data.current.wind_kph)
            WeatherInfoRow("Pressure", data.current.pressure_mb)
            WeatherInfoRow("Visibility", data.current.vis_km)
        }
    }
}

@Composable
fun WeatherInfoRow(title: String, value: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            modifier = Modifier.padding(start = 12.dp, bottom = 10.dp)
        )

        Text(
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
            modifier = Modifier.padding(end = 12.dp, bottom = 10.dp)
        )
    }
}
