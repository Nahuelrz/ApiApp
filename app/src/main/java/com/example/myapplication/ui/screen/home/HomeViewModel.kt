package com.example.myapplication.ui.screen.home

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.domain.model.AOTCharacter
import com.example.myapplication.domain.usecase.GetAOTUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeViewModel : ViewModel() {
    private val GetAOTUseCase = GetAOTUseCase()

    private val _isLoading = mutableStateOf(true)
    val isLoading = _isLoading

    private val _allCharacters = mutableStateOf<List<AOTCharacter>>(listOf())
    private val _CharactersList = mutableStateOf<List<AOTCharacter>>(listOf())
    val CharactersList = _CharactersList

    private val _searchQuery = mutableStateOf("")
    val searchQuery = _searchQuery

    init {
        getCharacters()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterCharacters(query)
    }

    private fun filterCharacters(query: String) {
        _CharactersList.value = if (query.isBlank()) {
            _allCharacters.value
        } else {
            _allCharacters.value.filter { character ->
                character.name.contains(query, ignoreCase = true)
            }
        }
    }

    private fun getCharacters() {
        Log.d("HomeViewModel", "Starting to fetch characters...")
        CoroutineScope(Dispatchers.IO).launch {
            val result = GetAOTUseCase()
            withContext(Dispatchers.Main) {
                _isLoading.value = false
                if (result.isSuccess) {
                    val characters = result.getOrNull() ?: emptyList()
                    Log.d("HomeViewModel", "Success! Got ${characters.size} characters")
                    _allCharacters.value = characters
                    _CharactersList.value = characters
                } else {
                    val exception = result.exceptionOrNull()
                    Log.e(
                        "HomeViewModel",
                        "Error fetching characters: ${exception?.message}",
                        exception
                    )
                    exception?.printStackTrace()
                }
            }
        }
    }
}
