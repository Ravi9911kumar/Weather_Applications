package com.example.weatherapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import com.example.weatherapplication.api.NetworkState
import com.example.weatherapplication.viewModels.WeatherViewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapplication.model.WeatherApiModel

@Composable
fun MainScreen(viweModel: WeatherViewModels) {

    val wather = viweModel.weatherM.collectAsState()
    val text = remember {
        mutableStateOf(" ")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(45.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            OutlinedTextField(
                value = text.value,
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp),
                onValueChange = {
                    text.value = it

                },
                label = {
                    Text(text = "Enter the City name")
                })
            Spacer(modifier = Modifier.height(40.dp))
            IconButton(
                onClick = {
                    viweModel.getcity(text.value)

                },

                ) {
                Icon(
                    imageVector = Icons.Default.Search, contentDescription = "Search",
                    modifier = Modifier
                        .background(Color.Blue)
                        .padding(3.dp)
                        .size(50.dp)
                        .background(color = Color.Magenta)
                )
            }


        }
        when (val result = wather.value) {
            NetworkState.Empty -> {

                Column(modifier = Modifier.fillMaxSize().padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Search Weather.....",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp)

                }
            }

            NetworkState.Loading -> {
                Column(modifier = Modifier.fillMaxSize().padding(10.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {

                    CircularProgressIndicator()
                }
            }

            is NetworkState.error<*> -> {
                Text(text = result.message.toString())
            }

            is NetworkState.success<*> -> {
                WeatherDetails(data = result.data as WeatherApiModel)

            }
        }

    }

}

@Composable
fun WeatherDetails(data: WeatherApiModel) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(5.dp)
            .background(color = Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn, contentDescription = "Search",
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(9.dp))
            Text(text = data.location.name, color = Color.Blue, fontSize = 20.sp)
            Spacer(modifier = Modifier.width(15.dp))
            Text(
                text = data.location.country,
                color = Color.Blue,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                fontFamily = FontFamily.Serif
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = data.current.temp_c,
            fontSize = 50.sp,
            color = Color.Blue,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif
        )
        Spacer(Modifier.height(20.dp))

        AsyncImage(
            modifier = Modifier.size(220.dp),
            model = "https:${data.current.condition.icon}".replace("64x64", "128x128"),
            contentDescription = "icon"
        )
        Spacer(modifier = Modifier.height(10.dp))
        if (data.current.condition.text != null) {
            Text(
                text = data.current.condition.text.toString(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(40.dp))

            Card(
            modifier = Modifier.padding(3.dp).background(Color.Gray).padding(6.dp)
            ){
                Column(modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly) {
                       SimpleDesign(key = "Humidity",value = data.current.humidity)
                        Spacer(modifier = Modifier.width(20.dp))
                        SimpleDesign(key = "Wind",value = data.current.wind_kph)
                    }
                    Spacer(modifier = Modifier.height(25.dp))
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly) {
                        SimpleDesign(key = "Pressure",value = data.current.pressure_mb)
                        Spacer(modifier = Modifier.width(20.dp))
                        SimpleDesign(key = "Visibility",value = data.current.vis_km)

                    }
                    Spacer(modifier = Modifier.height(25.dp))
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly) {
                        SimpleDesign(key = "Clound",value = data.current.cloud)
                        Spacer(modifier = Modifier.width(20.dp))
                        SimpleDesign(key = "Update",value = data.current.wind_degree)

                    }
                }

            }
        }

    }
    
}

@Composable
fun SimpleDesign(key: String, value: String) {
    Column() {
        Text(text = key, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,fontSize = 20.sp)
        Spacer(modifier = Modifier.height(7.dp))
        Text(text = value,fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold)
    }
    
}
