package com.example.myapplication.characters.paradox

import com.example.myapplication.R
import com.example.myapplication.model.Character

val ParadoxData = Character(
    id = 2,
    name = "Paradox",
    level = "Caballero de Oro (Omega)",
    status = "Desconocido",
    origin = "Saint Seiya Omega",
    loyalty = "Pallas / Atenea",
    specialAttacks = listOf("Crossroad Mirage", "Final Destiny", "Scarlet Janus"),
    mainImage = R.drawable.paradox,
    gallery = listOf(R.drawable.paradox_1, R.drawable.paradox_2, R.drawable.paradox_3, R.drawable.paradox_4),
    lore = "La primera mujer Santo de Géminis en la era de Omega. Su amor obsesivo y su odio extremo reflejan la dualidad de su constelación.",
    attributes = "Fuerza: B, Agilidad: A, Sabiduría: A, Cosmos: S",
    powers = "Crossroad Mirage, Final Destiny, Scarlet Janus.",
    model3D = "paradox3D"
)
