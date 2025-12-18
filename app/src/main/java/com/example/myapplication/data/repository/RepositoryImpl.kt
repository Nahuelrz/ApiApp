package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.remote.ApiInterface
import com.example.myapplication.data.remote.toDomain
import com.example.myapplication.domain.model.AOTCharacter
import com.example.myapplication.domain.repository.Repository

class RepositoryImpl() : Repository {
    private val apiInterface: ApiInterface = ApiInterface.create()

    override suspend fun getCharacters(): Result<ArrayList<AOTCharacter>> {
        val aotCharactersArrayList = ArrayList<AOTCharacter>()
        return try {
            Log.d("RepositoryImpl", "Starting to fetch characters from API")
            
            val firstPage = apiInterface.getCharacters(page = 1)
            val totalPages = firstPage.info.pages

            Log.d("RepositoryImpl", "Total pages: $totalPages")

            for (page in 1..totalPages) {
                val response = apiInterface.getCharacters(page = page)
                for (character in response.results) {
                    aotCharactersArrayList.add(character.toDomain())
                }
                Log.d("RepositoryImpl", "Loaded page $page of $totalPages")
            }

            Log.d("RepositoryImpl", "Total characters loaded: ${aotCharactersArrayList.size}")
            Result.success(aotCharactersArrayList)
        } catch (e: Exception) {
            Log.e("RepositoryImpl", "Error loading characters: ${e.message}", e)
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun getCharacterById(id: Int): Result<AOTCharacter> {
        return try {
            val response = apiInterface.getCharacterById(id)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

