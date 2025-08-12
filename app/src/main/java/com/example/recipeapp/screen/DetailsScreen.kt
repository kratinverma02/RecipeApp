package com.example.recipeapp.screen
import android.R
import android.R.attr.shape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter

@Composable
fun DetailsScreen(
    difficulty: String,
    image: String,
    ingredients: List<String>,
    instructions: List<String>,
    name: String,
    prepTimeMinutes: Int,
    rating: Double
){
    val verticalScrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(verticalScrollState)
    ) {
            RecipeDetails(
                difficulty = difficulty,
                image = image,
                ingredients = ingredients,
                instructions = instructions,
                name = name,
                prepTimeMinutes = prepTimeMinutes,
                rating = rating
            )
    }
}

@Composable
fun RecipeDetails(
    difficulty: String,
    image: String,
    ingredients: List<String>,
    instructions: List<String>,
    name: String,
    prepTimeMinutes: Int,
    rating: Double
) {
    Column() {
        Box{
            AsyncImage(
                model = image,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Card(
                modifier = Modifier.padding(top = 350.dp).fillMaxWidth().fillMaxHeight(),
                shape = RoundedCornerShape(30.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFD1DBE2)
                )

            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0B2F48)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.DateRange,
                                contentDescription = "Timing",
                                tint = Color(0xFF0B2F48)
                            )
                            Text(
                                text = "$prepTimeMinutes min",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF0B2F48)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = "Difficulty",
                                tint = Color(0xFF0B2F48)
                            )
                            Text(
                                text = "$rating",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF0B2F48)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Build,
                                contentDescription = "Difficulty",
                                tint = Color(0xFF0B2F48)
                            )
                            Text(
                                text = "$difficulty",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF0B2F48)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Ingredients:",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0B2F48)
                    )
                    ingredients.forEach { ingredient ->
                        Text(
                            text = "-> $ingredient",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.DarkGray,
                            fontFamily = FontFamily.SansSerif
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Instructions:",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0B2F48)
                    )
                    instructions.forEachIndexed { index, instruction ->
                        Text(
                            text = "${index + 1}. $instruction",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.DarkGray,
                            fontFamily = FontFamily.SansSerif
                        )
                    }
                }
            }
        }
    }
}
