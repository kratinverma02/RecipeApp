package com.example.recipeapp.screen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.recipeapp.screen.DetailsScreen
import com.example.recipeapp.screen.HomeScreen
import com.example.recipeapp.viewModals.RecipeViewModal
import kotlin.String

@Composable
fun NavApp(viewModal: RecipeViewModal){
val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.MainScreenRoutes){
        composable<Routes.MainScreenRoutes>{
            HomeScreen(viewModal=viewModal,navController=navController)
        }
        composable<Routes.DetailScreenRoutes>{
            val data = it.toRoute<Routes.DetailScreenRoutes>()
            DetailsScreen(
                difficulty = data.difficulty,
                image = data.image,
                ingredients = data.ingredients,
                instructions = data.instructions,
                name = data.name,
                prepTimeMinutes = data.prepTimeMinutes,
                rating = data.rating,
            )
        }
    }
}