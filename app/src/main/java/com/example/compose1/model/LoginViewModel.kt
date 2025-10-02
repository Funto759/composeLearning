package com.example.compose1.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose1.data.Weather
import com.example.compose1.network.ApiState
import com.example.compose1.network.safeApiCall
import com.example.compose1.util.ResultWrapper
import com.example.compose1.util.WeatherApiKey
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
val api : ApiState
) : ViewModel() {


    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState  = _uiState.asStateFlow()
    private val _email = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    private val _search = MutableStateFlow("")
    val email : StateFlow<String> = _email
    val password : StateFlow<String> = _password
    val search : StateFlow<String> = _search


    init {
        viewModelScope.launch {
            search
                .map { q -> q.ifEmpty { "Lagos" } }
                .distinctUntilChanged()
                .collect { q ->
                    if (q == "Lagos")
                    getWeatherDetails(q) }

        }
    }

    fun updateEmail(newEmail : String){
        _email.value = newEmail
    }

    fun updateSearch(newEmail : String){
        _search.value = newEmail
    }
    fun updatePassword(newPassword : String){
        _password.value = newPassword

    }

    val isValid = combine(email, password) { e, p ->
        e.isNotEmpty() && p.isNotEmpty()
    }

    fun getWeatherDetails(location:String){
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = WeatherUiState.Loading

            when(val response =
                safeApiCall { api.getLocationWeather(WeatherApiKey.API_KEY, location, "no") }){
                is ResultWrapper.Success -> {
                    _uiState.value = WeatherUiState.Success(response.value.body())
                }
                is ResultWrapper.GenericError -> {
                    _uiState.value = WeatherUiState.Error(response.error)
                }
                else -> {}
            }
        }
    }




sealed class WeatherUiState(){
    object Loading : WeatherUiState()
    object Idle : WeatherUiState()
    data class Success(val weather: Weather?) : WeatherUiState()
    data class Error(val message : String) : WeatherUiState()
}
}