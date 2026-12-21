package com.example.weather

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class GeocodingService {

    companion object {
        private const val BASE_URL = "https://geocoding-api.open-meteo.com"
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: GeocodingApi = retrofit.create(GeocodingApi::class.java)
}