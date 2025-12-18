package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.AOTCharacter

interface Repository {
    suspend fun getCharacters(): Result<ArrayList<AOTCharacter>>
    suspend fun getCharacterById(id: Int): Result<AOTCharacter>


}
