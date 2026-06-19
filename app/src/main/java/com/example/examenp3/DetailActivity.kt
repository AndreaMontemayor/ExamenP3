package com.example.examenp3

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examenp3.model.Character

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
}

@Composable
fun DetailScreen(
    character: Character,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onCall: (String) -> Unit,
    onShare: (String) -> Unit,
    onLocation: (String) -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF000814), Color(0xFF001D3D), Color(0xFF003566))
                )
            )
    ) {
        if (isLandscape) {
            LandscapeLayout(character, onCall, onShare, onLocation)
        } else {
            PortraitLayout(character, onCall, onShare, onLocation)
        }

        // Navigation Arrows Area (Clickable bars at the edges)
        Box(modifier = Modifier.fillMaxSize()) {
            // Left Click Area (Previous)
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(80.dp)
                    .align(Alignment.CenterStart)
                    .clickable { onPrevious() },
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.3f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Anterior",
                        tint = Color.White,
                        modifier = Modifier.padding(8.dp).size(40.dp)
                    )
                }
            }

            // Right Click Area (Next)
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(80.dp)
                    .align(Alignment.CenterEnd)
                    .clickable { onNext() },
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.3f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "Siguiente",
                        tint = Color.White,
                        modifier = Modifier.padding(8.dp).size(40.dp)
                    )
                }
            }
        }

        // Back Button
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .padding(16.dp)
                .clickable { onBack() }
                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color(0xFFFFD700))
            Text(" VOLVER", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PortraitLayout(
    character: Character,
    onCall: (String) -> Unit,
    onShare: (String) -> Unit,
    onLocation: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 32.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(400.dp)) {
            Image(
                painter = painterResource(id = character.mainImage),
                contentDescription = character.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            CharacterInfoContent(character, onCall, onShare, onLocation)
        }
    }
}

@Composable
fun LandscapeLayout(
    character: Character,
    onCall: (String) -> Unit,
    onShare: (String) -> Unit,
    onLocation: (String) -> Unit
) {
    Row(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(start = 80.dp, end = 16.dp, top = 16.dp, bottom = 16.dp) // Adjusted padding for left arrow area
        ) {
            CharacterInfoContent(character, onCall, onShare, onLocation)
        }
        Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
            Image(
                painter = painterResource(id = character.mainImage),
                contentDescription = character.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun CharacterInfoContent(
    character: Character,
    onCall: (String) -> Unit,
    onShare: (String) -> Unit,
    onLocation: (String) -> Unit
) {
    Text(
        text = character.name.uppercase(),
        style = MaterialTheme.typography.headlineLarge,
        color = Color(0xFFFFD700),
        fontWeight = FontWeight.Bold
    )
    Text(text = character.zodiacSign, color = Color.White.copy(alpha = 0.7f), fontSize = 18.sp)
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        ActionButton(icon = Icons.Default.Phone, label = "Llamar") { onCall(character.phoneNumber) }
        ActionButton(icon = Icons.Default.Share, label = "Compartir") { 
            onShare("Mira a ${"$"}{character.name}, el caballero de ${"$"}{character.zodiacSign}. Historia: ${"$"}{character.lore}") 
        }
        ActionButton(icon = Icons.Default.LocationOn, label = "Mapa") { onLocation(character.mapLocation) }
    }

    Spacer(modifier = Modifier.height(24.dp))

    InfoItem(title = "HISTORIA", content = character.lore)
    InfoItem(title = "ARMADURA", content = character.armor)
    InfoItem(title = "EDAD", content = character.age)
    InfoItem(title = "ATAQUES ESPECIALES", content = character.specialAttacks.joinToString(", "))
    InfoItem(title = "DATOS CURIOSOS", content = character.funFacts)
    InfoItem(title = "INFO ADICIONAL", content = character.additionalInfo)

    Spacer(modifier = Modifier.height(16.dp))
    GallerySection(character)
}

@Composable
fun ActionButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(icon, contentDescription = label, tint = Color(0xFFFFD700), modifier = Modifier.size(28.dp))
        Text(label, color = Color.White, fontSize = 12.sp)
    }
}

@Composable
fun InfoItem(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(text = title, color = Color(0xFFFFD700), fontSize = 14.sp, fontWeight = FontWeight.Bold)
        Text(text = content, color = Color.White, fontSize = 16.sp)
    }
}

@Composable
fun GallerySection(character: Character) {
    Text("GALERÍA", color = Color(0xFFFFD700), fontSize = 14.sp, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
        character.gallery.forEach { imgRes ->
            Card(
                modifier = Modifier.size(150.dp).padding(end = 8.dp),
                border = BorderStroke(1.dp, Color(0xFFFFD700).copy(0.3f))
            ) {
                Image(
                    painter = painterResource(id = imgRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
