package com.example.weatherapplication.api

import com.example.weatherapplication.model.WeatherApiModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

// https://api.weatherapi.com/v1/current.json?key=0829d403332444d7b3a150217251609&q=London&aqi=no


interface WeatherApi {
    @GET("/v1/current.json")
    suspend fun Weather(
        @Query("key") apikey:String,
        @Query("q") city:String
    ):Response<WeatherApiModel>
}