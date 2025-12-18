package com.example.myapplication.domain.model

data class Group(
    val name: String,
    val sub_groups: List<String>
)