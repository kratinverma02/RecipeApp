package com.example.recipeapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.recipeapp.network.Recipe
import com.example.recipeapp.screen.nav.Routes
import com.example.recipeapp.viewModals.RecipeViewModal
import java.nio.file.WatchEvent

@Composable
fun HomeScreen(viewModal: RecipeViewModal,navController: NavController) {
    val res=viewModal.res.value?.recipes ?: emptyList()
    Column(
        modifier = Modifier.background(color = Color(0xFFD1DBE2))
    ) {
        MyTopAppBar()
        SearchBar()
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(res) {
                RecipeCard(
                    name = it.name,
                    image = it.image,
                    cuisine = it.cuisine,
                    mealType = it.mealType,
                    caloriesPerServing = it.caloriesPerServing,
                    rating = it.rating,
                    servings = it.servings,
                    onClick = {navController.navigate(Routes.DetailScreenRoutes(
                        difficulty = it.difficulty,
                        image = it.image,
                        ingredients = it.ingredients,
                        instructions = it.instructions,
                        name = it.name,
                        prepTimeMinutes = it.prepTimeMinutes,
                        rating = it.rating
                    ))}
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(){
    TopAppBar(
        title = {
            Text(text = "Recipe App", fontSize = 30.sp,color = Color(0xFF0B2F48),
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif)
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFFD1DBE2),
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun SearchBar(){
    Text(text = "What are you craving today?",
        modifier =Modifier.padding(start = 16.dp,bottom = 16.dp),
        color = Color(0xFF0B2F48)
    )
}

@Composable
fun RecipeCard(
    onClick :() ->Unit,
    name : String?,
    image : String?,
    cuisine : String?,
    mealType : List<String> = emptyList(),
    caloriesPerServing : Int?,
    rating : Double?,
    servings : Int?
){
    Card(
        modifier = Modifier
            .fillMaxWidth().height(220.dp)
            .padding(8.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF15476E)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp, end = 12.dp)
            ) {
                Text(
                    text = name.toString(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${cuisine} • ${mealType.joinToString()}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = "Rating", tint = Color(0xFFDE7B10))
                        Spacer(modifier = Modifier.padding(end = 4.dp))
                        Text(
                            "${rating}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = "Calories",
                            tint = Color(0xFFAD3A3A)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            "${caloriesPerServing} kcal",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = "Serving", tint = Color.White)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "${servings} serve",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            AsyncImage(
                model = image,
                contentDescription = null,
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
        }


    }
}