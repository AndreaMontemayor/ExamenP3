package com.example.myapplication.characters.cain

import com.example.myapplication.R
import com.example.myapplication.model.Character

val CainData = Character(
    id = 4,
    name = "Caín",
    level = "Caballero de Oro (Siglo XVIII)",
    status = "Desaparecido",
    origin = "Next Dimension",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Kishidō", "Genma Ken"),
    mainImage = R.drawable.cain,
    gallery = listOf(R.drawable.cain_1, R.drawable.cain_2, R.drawable.cain_3, R.drawable.cain_4),
    lore = "El Santo de Géminis del siglo XVIII en Next Dimension. Es un hombre de gran rectitud, pero vive atormentado por la 'broma de los dioses' que habita en él.",
    attributes = "Fuerza: S, Agilidad: A, Sabiduría: S, Cosmos: S",
    powers = "Gran poder destructivo físico y espiritual.",
    model3D = "cain3D"
)
