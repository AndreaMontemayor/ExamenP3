package com.example.myapplication.characters.integra

import com.example.myapplication.R
import com.example.myapplication.model.Character

val IntegraData = Character(
    id = 3,
    name = "Integra",
    level = "Caballero de Oro (Omega)",
    status = "Viva",
    origin = "Saint Seiya Omega",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Céline Mirage"),
    mainImage = R.drawable.integra,
    gallery = listOf(R.drawable.integra_1, R.drawable.integra_2, R.drawable.integra_3, R.drawable.integra_4),
    lore = "Hermana gemela de Paradox. A diferencia de su hermana, su lealtad a Atenea es inquebrantable y posee una voluntad de hierro.",
    attributes = "Fuerza: A, Agilidad: A, Sabiduría: S, Cosmos: A",
    powers = "Galaxian Explosion, Another Dimension.",
    model3D = "integra3D"
)
