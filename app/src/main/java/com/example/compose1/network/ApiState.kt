package com.example.compose1.network


import com.example.compose1.data.Weather
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query
import javax.inject.Inject

interface ApiState {

    @GET("current.json")
    suspend fun getLocationWeather(
        @Query("key") key: String,
        @Query("q") q: String,
        @Query("aqi") aqi: String
    ) : Response<Weather>

}

open class NetworkService @Inject constructor(val retrofit: Retrofit) {
    val api: ApiState
        get() = retrofit.create(ApiState::class.java)
}