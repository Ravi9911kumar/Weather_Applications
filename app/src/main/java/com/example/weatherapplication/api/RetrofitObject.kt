package com.example.weatherapplication.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


// https://api.weatherapi.com/v1/current.json?key=0829d403332444d7b3a150217251609&q=London&aqi=no

object RetrofitObject {
    const val api = "https://api.weatherapi.com"

    private fun getInstance (): Retrofit{
        return Retrofit.Builder().baseUrl(api)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    val weatherApi: WeatherApi = getInstance().create(WeatherApi::class.java)

}