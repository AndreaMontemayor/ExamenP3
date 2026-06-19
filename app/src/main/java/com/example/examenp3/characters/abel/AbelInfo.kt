package com.example.examenp3.characters.abel

import com.example.examenp3.R
import com.example.examenp3.model.Character

val AbelData = Character(
    id = 5,
    name = "Abel",
    level = "Caballero de Oro (Siglo XVIII)",
    status = "Desaparecido",
    origin = "Next Dimension",
    loyalty = "Él mismo / Hades",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Genma Ken"),
    mainImage = R.drawable.abel,
    gallery = listOf(R.drawable.abel1, R.drawable.abel2, R.drawable.abel3, R.drawable.abel4),
    lore = "Hermano de Caín. Representa el lado maligno que surge de la anomalía física de su hermano. Es astuto y despiadado.",
    attributes = "Fuerza: A, Agilidad: S, Sabiduría: B, Cosmos: A",
    powers = "Galaxian Explosion, Genma Ken.",
    model3D = "https://modelviewer.dev/shared-assets/models/Astronaut.glb",
    modelUrl = TODO(),
    phoneNumber = TODO(),
    locationUrl = TODO() // URL HTTPS del modelo 3D
)
