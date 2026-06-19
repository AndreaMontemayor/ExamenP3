package com.example.examenp3.characters.cain

import com.example.examenp3.R
import com.example.examenp3.model.Character

val CainData = Character(
    id = 4,
    name = "Caín",
    zodiacSign = "Géminis",
    age = "25 años",
    armor = "Armadura de Oro de Géminis",
    level = "Caballero de Oro (Siglo XVIII)",
    status = "Desaparecido",
    origin = "Next Dimension",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Kishidō", "Genma Ken"),
    mainImage = R.drawable.cain,
    gallery = listOf(R.drawable.cain1, R.drawable.cain2, R.drawable.cain3, R.drawable.cain4),
    lore = "El Santo de Géminis del siglo XVIII en Next Dimension. Es un hombre de gran rectitud, pero vive atormentado por la 'broma de los dioses' que habita en él.",
    attributes = "Fuerza: S, Agilidad: A, Sabiduría: S, Cosmos: S",
    powers = "Gran poder destructivo físico y espiritual.",
    funFacts = "Es el hermano mayor de Abel.",
    additionalInfo = "Se dice que es el Caballero de Géminis más poderoso de su era."
)
