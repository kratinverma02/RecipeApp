package com.example.recipeapp.viewModals

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.network.RecipeModals
import com.example.recipeapp.repo.Repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RecipeViewModal() : ViewModel() {
    val res = mutableStateOf<RecipeModals?>(null)
    val repo = Repo()

    init {
        fetchData()
    }

    fun fetchData(){
        viewModelScope.launch(Dispatchers.IO){
            res.value=repo.fetchRecipeFromApi().body()
        }
    }
}