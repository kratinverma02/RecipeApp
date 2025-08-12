package com.example.recipeapp.screen.nav

import kotlinx.serialization.Serializable

sealed class Routes {
    @Serializable
    object MainScreenRoutes

    @Serializable
    data class DetailScreenRoutes(
        val difficulty: String,
        val image: String,
        val ingredients: List<String>,
        val instructions: List<String>,
        val name: String,
        val prepTimeMinutes: Int,
        val rating: Double

    )

}