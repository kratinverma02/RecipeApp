package com.example.recipeapp.repo

import com.example.recipeapp.network.RecipeModals
import com.example.recipeapp.network.RetrofitClient
import retrofit2.Response


class Repo {
    suspend fun fetchRecipeFromApi() : Response<RecipeModals>{
        return RetrofitClient.retrofit.getRecipes()
    }

}