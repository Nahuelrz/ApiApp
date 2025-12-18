package com.example.myapplication.ui.screen.settings

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SettingsViewModel : ViewModel() {
    var showMode = mutableStateOf("List")
        private set

    fun setShowMode(mode: String) {
        showMode.value = mode
    }
}
