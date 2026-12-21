package com.example.weather

import android.util.Log
import androidx.lifecycle.MutableLiveData
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class WeatherRepository {

    private val weatherService = WeatherRetrofitService()
    private val geocodingService = GeocodingService()

    fun fetchWeather(city: String, resultLD: MutableLiveData<String>) {
        resultLD.value = "Поиск города..."
        val geoCall = geocodingService.api.searchCity(city)
        geoCall.enqueue(object : Callback<GeocodingResponse> {
            override fun onResponse(
                call: Call<GeocodingResponse>,
                response: Response<GeocodingResponse>
            ) {
                if (response.isSuccessful) {
                    val results = response.body()?.results
                    if (results.isNullOrEmpty()) {
                        resultLD.value = "Город «$city» не найден"
                        return
                    }
                    val geo = results.first()
                    loadWeather(geo.name, geo.latitude, geo.longitude, resultLD)
                } else {
                    resultLD.value = "Ошибка геокодинга: HTTP ${response.code()}"
                }
            }

            override fun onFailure(call: Call<GeocodingResponse>, t: Throwable) {
                Log.d("WeatherClient", "Geocoding error: ${t.message}")
                resultLD.value = "Ошибка сети (геокодинг): ${t.message}"
            }
        })
    }

    private fun loadWeather(
        city: String,
        lat: Double,
        lon: Double,
        resultLD: MutableLiveData<String>
    ) {
        resultLD.value = "Загрузка погоды..."
        val call: Call<WeatherResponse> = weatherService.api.getWeather(lat, lon)
        call.enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {
                if (response.isSuccessful) {
                    val w = response.body()
                    if (w != null) {
                        val cw = w.currentWeather
                        resultLD.value =
                            "Город: $city\n" +
                                    "Температура: ${cw.temperature}°C\n" +
                                    "Ветер: ${cw.windSpeed} м/с\n" +
                                    "Направление ветра: ${cw.windDirection}°\n" +
                                    "Код погоды: ${cw.weatherCode}\n" +
                                    "Время: ${cw.time}"
                    } else {
                        resultLD.value = "Пустой ответ сервера"
                    }
                } else {
                    val err = response.errorBody()?.string()
                    resultLD.value = "Ошибка: HTTP ${response.code()} $err"
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                Log.d("WeatherClient", "Weather error: ${t.message}")
                resultLD.value = "Ошибка сети: ${t.message}"
            }
        })
    }
}