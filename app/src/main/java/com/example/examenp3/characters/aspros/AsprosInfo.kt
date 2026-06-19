package com.example.examenp3.characters.aspros

import com.example.examenp3.R
import com.example.examenp3.model.Character

val AsprosData = Character(
    id = 6,
    name = "Aspros",
    zodiacSign = "Géminis",
    age = "27 años",
    armor = "Armadura de Oro de Géminis (The Lost Canvas)",
    level = "Caballero de Oro (Lost Canvas)",
    status = "Fallecido / Redimido",
    origin = "The Lost Canvas",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Arc Impulse"),
    mainImage = R.drawable.aspros,
    gallery = listOf(
        R.drawable.aspros1,
        R.drawable.aspros2,
        R.drawable.aspros3,
        R.drawable.aspros4
    ),
    lore = "El Santo de Géminis de la era de The Lost Canvas. Su ambición lo llevó a la traición, pero su alma buscó la redención en la batalla final contra Mephistopheles.",
    attributes = "Fuerza: S, Agilidad: S, Sabiduría: A, Cosmos: S",
    powers = "Galaxian Explosion, Another Dimension, Arc Impulse.",
    funFacts = "Fue candidato a Patriarca antes de su traición.",
    additionalInfo = "Logró derrotar a su hermano Defteros y luego a Youma de Mefistófeles."
)
