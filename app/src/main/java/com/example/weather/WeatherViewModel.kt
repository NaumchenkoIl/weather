package com.example.weather

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class WeatherViewModel : ViewModel() {

    val resultLiveData = MutableLiveData<String>("")
    private val repository = WeatherRepository()

    fun getWeather(city: String) {
        repository.fetchWeather(city, resultLiveData)
    }
}