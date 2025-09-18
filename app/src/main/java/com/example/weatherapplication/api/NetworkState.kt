package com.example.weatherapplication.api

sealed class NetworkState<out T> {
    data class success<out T>( val data :T): NetworkState<T>()
    data class  error<out T>(val message:String): NetworkState<T>()
    object Loading : NetworkState<Nothing>()
    object Empty : NetworkState<Nothing>()


}