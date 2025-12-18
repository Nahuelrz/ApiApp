package com.example.myapplication.ui.screen.favorite

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.FavoriteCharacterEntity
import com.example.myapplication.domain.model.AOTCharacter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).favoriteCharacterDao()

    private val _favoriteCharacters = MutableStateFlow<List<FavoriteCharacterEntity>>(emptyList())
    val favoriteCharacters: StateFlow<List<FavoriteCharacterEntity>> = _favoriteCharacters

    private val _favoriteIds = mutableStateOf<Set<Int>>(emptySet())
    val favoriteIds = _favoriteIds

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            dao.getAllFavorites().collect { favorites ->
                _favoriteCharacters.value = favorites
                _favoriteIds.value = favorites.map { it.id }.toSet()
            }
        }
    }

    fun toggleFavorite(character: AOTCharacter) {
        viewModelScope.launch {
            val isFav = dao.isFavorite(character.id)
            if (isFav) {
                dao.deleteFavorite(character.id)
            } else {
                dao.insertFavorite(
                    FavoriteCharacterEntity(
                        id = character.id,
                        name = character.name,
                        img = character.img ?: "",
                        age = character.age
                    )
                )
            }
        }
    }

    fun deleteAllFavorites() {
        viewModelScope.launch {
            dao.deleteAllFavorites()
        }
    }
}
