package com.example.examenp3.characters.integra

import com.example.examenp3.R
import com.example.examenp3.model.Character

val IntegraData = Character(
    id = 3,
    name = "Integra",
    zodiacSign = "Géminis",
    age = "Unknown",
    armor = "Armadura de Oro de Géminis (Omega)",
    level = "Caballero de Oro (Omega)",
    status = "Viva",
    origin = "Saint Seiya Omega",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Céline Mirage"),
    mainImage = R.drawable.integra,
    gallery = listOf(
        R.drawable.integra1,
        R.drawable.integra2,
        R.drawable.integra3,
        R.drawable.integra4
    ),
    lore = "Hermana gemela de Paradox. A diferencia de su hermana, su lealtad a Atenea es inquebrantable y posee una voluntad de hierro.",
    attributes = "Fuerza: A, Agilidad: A, Sabiduría: S, Cosmos: A",
    powers = "Galaxian Explosion, Another Dimension.",
    funFacts = "Es la hermana gemela menor de Paradox.",
    additionalInfo = "Apareció para detener la traición de su hermana durante la guerra contra Pallas."
)
