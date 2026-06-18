package com.example.myapplication.characters.abel

import com.example.myapplication.R
import com.example.myapplication.model.Character

val AbelData = Character(
    id = 5,
    name = "Abel",
    level = "Caballero de Oro (Siglo XVIII)",
    status = "Desaparecido",
    origin = "Next Dimension",
    loyalty = "Él mismo / Hades",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Genma Ken"),
    mainImage = R.drawable.abel,
    gallery = listOf(R.drawable.abel_1, R.drawable.abel_2, R.drawable.abel_3, R.drawable.abel_4),
    lore = "Hermano de Caín. Representa el lado maligno que surge de la anomalía física de su hermano. Es astuto y despiadado.",
    attributes = "Fuerza: A, Agilidad: S, Sabiduría: B, Cosmos: A",
    powers = "Galaxian Explosion, Genma Ken.",
    model3D = "abel3D"
)
