package com.example.myapplication.domain.usecase

import com.example.myapplication.data.repository.RepositoryImpl
import com.example.myapplication.domain.repository.Repository

class GetAOTUseCase {
    private val repository: Repository = RepositoryImpl()

    suspend operator fun invoke() = repository.getCharacters()

    suspend operator fun invoke(id: Int) = repository.getCharacterById(id)
}