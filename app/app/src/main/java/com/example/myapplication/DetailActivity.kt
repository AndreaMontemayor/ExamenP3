package com.example.myapplication

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Share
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.myapplication.characters.abel.AbelData
import com.example.myapplication.characters.aspros.AsprosData
import com.example.myapplication.characters.cain.CainData
import com.example.myapplication.characters.deimos.DeimosData
import com.example.myapplication.characters.integra.IntegraData
import com.example.myapplication.characters.kanon.KanonData
import com.example.myapplication.characters.paradox.ParadoxData
import com.example.myapplication.characters.saga.SagaData
import com.example.myapplication.model.Character
import com.example.myapplication.ui.theme.MyApplicationTheme

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val character = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("character", Character::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("character") as? Character
        } ?: SagaData
        
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                DetailScreen(
                    initialCharacter = character,
                    onBack = { finish() }
                )
            }
        }
    }
}

@Composable
fun DetailScreen(initialCharacter: Character, onBack: () -> Unit) {
    val characters = listOf(
        SagaData, KanonData, ParadoxData, IntegraData, 
        CainData, AbelData, AsprosData, DeimosData
    )
    var currentIndex by remember { mutableIntStateOf(characters.indexOfFirst { it.id == initialCharacter.id }.coerceAtLeast(0)) }
    val character = characters[currentIndex]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF000814), Color(0xFF001D3D), Color(0xFF003566))
                )
            )
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            val (infoScroll, imageArea, leftArrow, rightArrow, backButton, technicalSpecs) = createRefs()

            // LADO DERECHO: Imagen principal (Fondo)
            Box(
                modifier = Modifier
                    .constrainAs(imageArea) {
                        top.linkTo(parent.top)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        start.linkTo(infoScroll.end)
                        width = Dimension.percent(0.65f)
                        height = Dimension.fillToConstraints
                    },
                contentAlignment = Alignment.BottomEnd
            ) {
                Image(
                    painter = painterResource(id = character.mainImage),
                    contentDescription = character.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }

            // SUPERIOR DERECHA: Información Técnica (PEGAJOSO Y COMPACTO, SIN ESPACIOS)
            Surface(
                modifier = Modifier
                    .constrainAs(technicalSpecs) {
                        top.linkTo(parent.top, margin = 12.dp)
                        end.linkTo(parent.end, margin = 12.dp)
                    }
                    .zIndex(20f),
                color = Color.Black.copy(alpha = 0.85f),
                shape = RoundedCornerShape(4.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFD700).copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)) {
                    TechnicalInfoRow(label = "ESTATUS", value = character.status)
                    TechnicalInfoRow(label = "ORIGEN", value = character.origin)
                    TechnicalInfoRow(label = "LEALTAD", value = character.loyalty)
                }
            }

            // LADO IZQUIERDO: Información textual completa + Galería (SCROLLABLE)
            Column(
                modifier = Modifier
                    .constrainAs(infoScroll) {
                        top.linkTo(parent.top, margin = 16.dp)
                        start.linkTo(parent.start, margin = 64.dp)
                        bottom.linkTo(parent.bottom, margin = 16.dp)
                        end.linkTo(imageArea.start, margin = 8.dp)
                        width = Dimension.percent(0.35f)
                        height = Dimension.fillToConstraints
                    }
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(44.dp))

                Text(
                    text = character.name.uppercase(),
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color(0xFFFFD700),
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Surface(
                    color = Color(0xFFFFD700).copy(alpha = 0.15f),
                    shape = RoundedCornerShape(2.dp),
                    modifier = Modifier.padding(vertical = 1.dp)
                ) {
                    Text(
                        text = character.level.uppercase(),
                        color = Color(0xFFFFD700),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                    )
                }
                
                InfoSection(title = "LORE", content = character.lore)
                
                // TÉCNICAS ESPECIALES (MÁS COMPACTAS Y PEGADAS)
                Column(modifier = Modifier.padding(vertical = 0.dp)) {
                    Text(
                        text = "TÉCNICAS ESPECIALES",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFFFFD700).copy(alpha = 0.7f),
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                    character.specialAttacks.forEach { attack ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 0.dp)) {
                            Box(modifier = Modifier.size(3.dp).background(Color(0xFFFFD700), CircleShape))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(text = attack, color = Color.White, fontSize = 11.sp)
                        }
                    }
                }

                InfoSection(title = "ATRIBUTOS", content = character.attributes)
                InfoSection(title = "PODERES", content = character.powers)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                GalleryCarousel(character = character)

                Spacer(modifier = Modifier.height(20.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ActionButton(icon = Icons.Default.Call, label = "Llamar")
                    ActionButton(icon = Icons.Default.Share, label = "Compartir")
                    ActionButton(icon = Icons.Default.LocationOn, label = "Ubicación")
                }
            }

            // BOTÓN VOLVER
            Row(
                modifier = Modifier
                    .constrainAs(backButton) {
                        top.linkTo(parent.top, margin = 12.dp)
                        start.linkTo(parent.start, margin = 12.dp)
                    }
                    .clickable { onBack() }
                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                    .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.4f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
                    .zIndex(25f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color(0xFFFFD700), modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("VOLVER", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }

            // NAVEGACIÓN LATERAL
            if (currentIndex > 0) {
                IconButton(
                    onClick = { currentIndex-- },
                    modifier = Modifier
                        .constrainAs(leftArrow) {
                            start.linkTo(parent.start, margin = 8.dp)
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                        }
                        .size(44.dp)
                        .zIndex(10f)
                        .background(Color(0xFFFFD700).copy(alpha = 0.35f), CircleShape)
                        .border(1.5.dp, Color(0xFFFFD700), CircleShape)
                ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.Black, modifier = Modifier.size(20.dp)) }
            }

            if (currentIndex < characters.size - 1) {
                IconButton(
                    onClick = { currentIndex++ },
                    modifier = Modifier
                        .constrainAs(rightArrow) {
                            end.linkTo(parent.end, margin = 8.dp)
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                        }
                        .size(44.dp)
                        .zIndex(10f)
                        .background(Color(0xFFFFD700).copy(alpha = 0.35f), CircleShape)
                        .border(1.5.dp, Color(0xFFFFD700), CircleShape)
                ) { Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color.Black, modifier = Modifier.size(20.dp)) }
            }
        }
    }
}

@Composable
fun TechnicalInfoRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 0.dp)) {
        Text(
            text = "$label: ",
            color = Color(0xFFFFD700),
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.2.sp
        )
        Text(
            text = value,
            color = Color.White,
            fontSize = 9.sp,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
fun GalleryCarousel(character: Character) {
    var galleryIndex by remember(character.id) { mutableIntStateOf(0) }
    
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("ÁLBUM DE COSMOS", style = MaterialTheme.typography.labelLarge, color = Color(0xFFFFD700).copy(alpha = 0.7f), fontWeight = FontWeight.Bold, fontSize = 11.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = { if (galleryIndex > 0) galleryIndex-- }, 
                enabled = galleryIndex > 0, 
                modifier = Modifier.size(32.dp).background(Color(0xFFFFD700).copy(alpha = 0.12f), CircleShape)
            ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp)) }
            
            Box(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .size(width = 160.dp, height = 160.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(painter = painterResource(id = character.gallery[galleryIndex]), null, modifier = Modifier.fillMaxSize().padding(6.dp), contentScale = ContentScale.Fit)
                Surface(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    color = Color.Black.copy(alpha = 0.75f),
                    shape = RoundedCornerShape(topStart = 6.dp)
                ) {
                    Text("FOTO ${galleryIndex + 1}/${character.gallery.size}", color = Color(0xFFFFD700), fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
            
            IconButton(
                onClick = { if (galleryIndex < character.gallery.size - 1) galleryIndex++ }, 
                enabled = galleryIndex < character.gallery.size - 1, 
                modifier = Modifier.size(32.dp).background(Color(0xFFFFD700).copy(alpha = 0.12f), CircleShape)
            ) { Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = Color(0xFFFFD700), modifier = Modifier.size(14.dp)) }
        }
    }
}

@Composable
fun InfoSection(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 0.dp)) {
        Text(text = title, style = MaterialTheme.typography.labelLarge, color = Color(0xFFFFD700).copy(alpha = 0.7f), fontWeight = FontWeight.Bold, fontSize = 11.sp)
        Text(text = content, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f), lineHeight = 14.sp, fontSize = 12.sp)
    }
}

@Composable
fun ActionButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick = { }, modifier = Modifier.size(36.dp).background(Color(0xFFFFD700), CircleShape)) 
        { Icon(icon, null, tint = Color.Black, modifier = Modifier.size(18.dp)) }
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White, fontSize = 9.sp)
    }
}
