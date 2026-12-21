package com.example.weather

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewModel = ViewModelProvider(this).get(WeatherViewModel::class.java)

        val cityInput: EditText = findViewById(R.id.city)
        val getButton: Button = findViewById(R.id.getWeather)
        val result: TextView = findViewById(R.id.result)

        getButton.setOnClickListener {
            val city = cityInput.text.toString().trim()
            if (city.isNotEmpty()) {
                viewModel.getWeather(city)
            } else {
                result.text = "Введите город"
            }
        }

        viewModel.resultLiveData.observe(this, Observer {
            result.text = it
        })
    }
}