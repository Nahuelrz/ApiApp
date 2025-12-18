package com.example.myapplication.ui.screen.detail

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.domain.model.AOTCharacter
import com.example.myapplication.domain.usecase.GetAOTUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailViewModel : ViewModel() {
    private val getAOTUseCase = GetAOTUseCase()

    private val _character = mutableStateOf<AOTCharacter?>(null)
    val character = _character

    private val _isLoading = mutableStateOf(true)
    val isLoading = _isLoading

    private val _error = mutableStateOf<String?>(null)
    val error = _error

    fun getCharacterById(id: Int) {
        Log.d("DetailViewModel", "Starting to fetch character with id: $id")
        CoroutineScope(Dispatchers.IO).launch {
            val result = getAOTUseCase(id)
            withContext(Dispatchers.Main) {
                _isLoading.value = false
                if (result.isSuccess) {
                    val character = result.getOrNull()
                    Log.d("DetailViewModel", "Success! Got character: ${character?.name}")
                    _character.value = character
                } else {
                    val errorMessage = result.exceptionOrNull()?.message ?: "Error desconocido"
                    Log.e("DetailViewModel", "Error fetching character", result.exceptionOrNull())
                    _error.value = errorMessage
                }
            }
        }
    }
}
