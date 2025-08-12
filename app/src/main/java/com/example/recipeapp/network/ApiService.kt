package com.example.recipeapp.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("recipes")
    suspend fun getRecipes(
        @Query("limit") limit: Int = 30,
        @Query("skip") skip: Int = 0
    ): Response<RecipeModals>
}