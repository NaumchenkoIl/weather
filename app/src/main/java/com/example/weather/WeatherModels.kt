package com.example.weather

import com.google.gson.annotations.SerializedName

class WeatherResponse(
    @SerializedName("current_weather") var currentWeather: CurrentWeather = CurrentWeather(),
    @SerializedName("latitude") var latitude: Double = 0.0,
    @SerializedName("longitude") var longitude: Double = 0.0
)

class CurrentWeather(
    @SerializedName("temperature") var temperature: Double = 0.0,
    @SerializedName("windspeed") var windSpeed: Double = 0.0,
    @SerializedName("winddirection") var windDirection: Double = 0.0,
    @SerializedName("weathercode") var weatherCode: Int = 0,
    @SerializedName("time") var time: String = ""
)

class GeocodingResponse(
    @SerializedName("results") var results: List<GeoResult> = listOf()
)

class GeoResult(
    @SerializedName("name") var name: String = "",
    @SerializedName("latitude") var latitude: Double = 0.0,
    @SerializedName("longitude") var longitude: Double = 0.0,
    @SerializedName("country") var country: String = ""
)