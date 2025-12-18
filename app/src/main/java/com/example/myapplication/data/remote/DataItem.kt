package com.example.myapplication.data.remote

import com.example.myapplication.domain.model.AOTCharacter
import com.example.myapplication.domain.model.Group
import com.example.myapplication.domain.model.Info
import com.example.myapplication.domain.model.Relative
import com.google.gson.annotations.SerializedName

data class ApiResponse(
    val info: Info,
    val results: List<DataItem>
)

data class DataItem(
    val age: String,
    val alias: List<String>,
    val birthplace: String,
    val episodes: List<String>,
    val gender: String,
    val groups: List<Group>,
    val height: String,
    val id: Int,
    val img: String?,
    val name: String,
    val occupation: String,
    val relatives: List<Relative>,
    val residence: String,
    val roles: List<String>,
    val species: List<String>,
    val status: String
)

fun DataItem.toDomain(): AOTCharacter {
    return AOTCharacter(
        age = age,
        alias = alias,
        birthplace = birthplace,
        episodes = episodes,
        gender = gender,
        groups = groups,
        height = height,
        id = id,
        img = img,
        name = name,
        occupation = occupation,
        relatives = relatives,
        residence = residence,
        roles = roles,
        species = species,
        status = status
    )
}