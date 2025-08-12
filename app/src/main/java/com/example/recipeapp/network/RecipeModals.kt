package com.example.recipeapp.network

data class RecipeModals(
    val limit: Int,
    val recipes: List<Recipe>,
    val skip: Int,
    val total: Int
)