package com.example.weatherapplication.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapplication.api.NetworkState
import com.example.weatherapplication.api.RetrofitObject
import com.example.weatherapplication.model.FreeFor
import com.example.weatherapplication.model.WeatherApiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModels : ViewModel() {
    val weatherapi = RetrofitObject.weatherApi

    private val _weatherM = MutableStateFlow<NetworkState<WeatherApiModel>>(NetworkState.Empty)
    val weatherM = _weatherM.asStateFlow()
    init {

        getcity("Delhi")
    }


    fun getcity(city :String){
        _weatherM.value = NetworkState.Loading
        viewModelScope.launch {
            val response = weatherapi.Weather(FreeFor.key,city)
            try {
                if (response.isSuccessful)
                {
                    response.body()?.let {
                        _weatherM.value = NetworkState.success(it)
                    }
                }else{
                    _weatherM.value = NetworkState.error(response.message())
                }
            }catch (e:Exception){
                    _weatherM.value = NetworkState.error(e.message.toString())
                }
            }


        }



    }
