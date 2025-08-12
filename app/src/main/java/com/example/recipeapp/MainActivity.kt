package com.example.recipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapp.screen.HomeScreen
import com.example.recipeapp.screen.nav.NavApp
import com.example.recipeapp.screen.ui.theme.RecipeAppTheme
import com.example.recipeapp.viewModals.RecipeViewModal
import kotlinx.coroutines.GlobalScope
import kotlin.math.log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
val viewModals : RecipeViewModal by viewModels()
        setContent {
            RecipeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavApp(viewModal = viewModals)
                }
            }
        }
    }
}
