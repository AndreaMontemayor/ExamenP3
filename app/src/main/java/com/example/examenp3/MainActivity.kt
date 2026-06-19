package com.example.examenp3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.examenp3.characters.abel.AbelData
import com.example.examenp3.characters.aspros.AsprosData
import com.example.examenp3.characters.cain.CainData
import com.example.examenp3.characters.Defteros.DefterosData
import com.example.examenp3.characters.integra.IntegraData
import com.example.examenp3.characters.kanon.KanonData
import com.example.examenp3.characters.paradox.ParadoxData
import com.example.examenp3.characters.saga.SagaData
import com.example.examenp3.model.Character
import com.example.examenp3.ui.theme.ExamenP3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ExamenP3Theme {
                val navController = rememberNavController()
                val allCharacters = listOf(
                    SagaData, KanonData, ParadoxData, IntegraData,
                    CainData, AbelData, AsprosData, DefterosData
                )

                NavHost(navController = navController, startDestination = "selection") {
                    composable("selection") {
                        MainSelectionScreen(
                            characters = allCharacters,
                            onCharacterClick = { character ->
                                navController.navigate("detail/${character.id}")
                            }
                        )
                    }
                    composable(
                        "detail/{characterId}",
                        arguments = listOf(navArgument("characterId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val characterId = backStackEntry.arguments?.getInt("characterId")
                        val currentIndex = allCharacters.indexOfFirst { it.id == characterId }
                        val character = if (currentIndex != -1) allCharacters[currentIndex] else SagaData
                        
                        DetailScreen(
                            character = character,
                            onBack = { navController.popBackStack() },
                            onNext = {
                                val nextIndex = (currentIndex + 1) % allCharacters.size
                                navController.navigate("detail/${allCharacters[nextIndex].id}") {
                                    popUpTo("selection") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onPrevious = {
                                val prevIndex = if (currentIndex <= 0) allCharacters.size - 1 else currentIndex - 1
                                navController.navigate("detail/${allCharacters[prevIndex].id}") {
                                    popUpTo("selection") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onCall = { number ->
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
                                startActivity(intent)
                            },
                            onShare = { text ->
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                startActivity(Intent.createChooser(intent, "Compartir Caballero"))
                            },
                            onLocation = { url ->
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                startActivity(intent)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MainSelectionScreen(characters: List<Character>, onCharacterClick: (Character) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredCharacters = characters.filter { 
        it.name.contains(searchQuery, ignoreCase = true) 
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF000814), Color(0xFF001D3D))
                )
            )
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3), // Adjusted for landscape
            contentPadding = PaddingValues(top = 64.dp, start = 16.dp, end = 16.dp, bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(3) }) {
                HeaderSection()
            }

            item(span = { GridItemSpan(3) }) {
                SearchBar(query = searchQuery, onQueryChange = { searchQuery = it })
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(filteredCharacters) { character ->
                CharacterGridCard(character, onCharacterClick)
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "SAINT SEIYA", style = MaterialTheme.typography.headlineMedium, color = Color(0xFFFFD700), fontWeight = FontWeight.ExtraBold, letterSpacing = 4.sp)
        Text(text = "GEMINI CHRONICLES", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.7f), letterSpacing = 2.sp)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)),
        placeholder = { Text("Buscar caballero...", color = Color.Gray) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFFFFD700)) },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.1f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.1f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        singleLine = true
    )
}

@Composable
fun CharacterGridCard(character: Character, onCharacterClick: (Character) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().aspectRatio(1.2f).clickable { onCharacterClick(character) }, // Adjusted aspectRatio for landscape cards
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFFFD700).copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth().padding(8.dp)) {
                Image(
                    painter = painterResource(id = character.mainImage),
                    contentDescription = character.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }
            Text(
                text = character.name.uppercase(),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth().background(Color(0xFFFFD700).copy(alpha = 0.1f)).padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}
