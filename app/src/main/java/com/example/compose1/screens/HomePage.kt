package com.example.compose1.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.compose1.data.Person
import com.example.compose1.data.Weather
import com.example.compose1.model.LoginViewModel
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomePage(navController: NavController, name : String, paddingValues: PaddingValues){
    val viewModel: LoginViewModel = hiltViewModel()
    val search by viewModel.search.collectAsState()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = search) {
        if (!search.isNullOrEmpty()) {
            delay(1500L)
            viewModel.getWeatherDetails(search)
        }
    }


    Column(modifier = Modifier.padding(paddingValues)) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            SearchBar(
                query = search,
                onQueryChange = { viewModel.updateSearch(it) },
                onSearch = {
                    viewModel.getWeatherDetails(it)
                },
                active = false,
                onActiveChange = { viewModel.updateSearch("") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(text = "Search") },
                trailingIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, null)
                    }
                }
            ) { }

        }

        when(val data = uiState){
            is LoginViewModel.WeatherUiState.Success -> {
                if (data.weather != null) {
                    WeatherHome(data.weather)
                }else{
                    ErrorCard("No Data")
                }

            }
            is LoginViewModel.WeatherUiState.Error -> {
                ErrorCard(data.message)
            }
            is LoginViewModel.WeatherUiState.Loading -> {
                LoadingCard()
            }
            else -> {}
        }

    }

}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherHome(data: Weather){
        Spacer(modifier = Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Bottom
            ) {
                Icon(Icons.Default.LocationOn, null)

                Spacer(modifier = Modifier.width(5.dp))

                Text(text = "${data.location.name}, ${data.location.country}",
                    fontSize = 30.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center)

            }

            Spacer(modifier = Modifier.height(18.dp))

            Text("${data.current.heatindex_c} ^C",
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center)

            Spacer(modifier = Modifier.weight(1f))

            AsyncImage(
                model = "https:${data.current.condition.icon}",
                contentDescription = null,
                modifier = Modifier.width(120.dp).height(120.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(data.current.condition.text)

            Spacer(modifier = Modifier.weight(1f))

            Column(modifier = Modifier.fillMaxWidth(),verticalArrangement = Arrangement.Bottom) {
                Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Bottom
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            WeatherKeyVal("Humidity", data.current.humidity.toString())
                            WeatherKeyVal("Wind Speed", data.current.wind_kph.toString() + " km/h")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            WeatherKeyVal("UV", data.current.uv.toString())
                            WeatherKeyVal("Participation", data.current.precip_mm.toString() + " mm")
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            WeatherKeyVal("Local Time", data.location.localtime)
                            WeatherKeyVal("Local Date", data.location.localtime_epoch.toString())
                        }
                    }
                }
            }
        }
}


@Composable
fun WeatherKeyVal(key : String, value : String) {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = key, fontWeight = FontWeight.SemiBold, color = Color.Gray)
    }
}

@Composable
fun HintCard(text: String) {
    Card(Modifier.fillMaxWidth().padding(12.dp)) {
        Text(text, Modifier.padding(16.dp))
    }
}

@Composable
fun LoadingCard() {
    Card(Modifier.fillMaxWidth().padding(12.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Loading…")
        }
    }
}

@Composable
fun ErrorCard(message: String) {
    Card(Modifier.fillMaxWidth().padding(12.dp)) {
        Text("Error: $message", Modifier.padding(16.dp), color = Color(0xFFB00020))
    }
}
