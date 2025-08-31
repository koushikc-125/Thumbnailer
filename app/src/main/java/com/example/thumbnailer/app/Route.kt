package com.example.thumbnailer.app

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object NavGraph : Route

    @Serializable
    data object HomeScreen : Route

    @Serializable
    data class DetailScreen(val id: String) : Route

    @Serializable
    data object SearchScreen : Route
}