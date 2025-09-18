package com.example.weatherapplication.model

data class Condition(
    val code: String,
    val icon: String?=null,
    val text: String ?=null
)