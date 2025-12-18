package com.example.myapplication.ui.navigation

import kotlinx.serialization.Serializable

sealed class Destinations {
    @Serializable
    object Home: Destinations()

    @Serializable
    data class Detail(val id: Int): Destinations()

    @Serializable
    object Favorite: Destinations()

    @Serializable
    object Settings: Destinations()

}
