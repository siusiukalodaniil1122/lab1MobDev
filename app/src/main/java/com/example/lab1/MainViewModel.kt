package com.example.lab1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var currentDestination by mutableStateOf(AppDestinations.PROFILE)
    var profileText by mutableStateOf("Ім'я: Олексій Коваленко")
    var settingsText by mutableStateOf("Доступно товарів: 127")

    fun changeProfileText() {
        profileText = if (profileText.contains("Олексій"))
            "Ім'я: Марія Шевченко"
        else
            "Ім'я: Олексій Коваленко"
    }

    fun changeSettingsText() {
        settingsText = if (settingsText.contains("127"))
            "Доступно товарів: 245"
        else
            "Доступно товарів: 127"
    }
}