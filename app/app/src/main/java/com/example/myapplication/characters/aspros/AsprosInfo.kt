package com.example.myapplication.characters.aspros

import com.example.myapplication.R
import com.example.myapplication.model.Character

val AsprosData = Character(
    id = 6,
    name = "Aspros",
    level = "Caballero de Oro (Lost Canvas)",
    status = "Fallecido / Redimido",
    origin = "The Lost Canvas",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Arc Impulse"),
    mainImage = R.drawable.aspros,
    gallery = listOf(R.drawable.aspros_1, R.drawable.aspros_2, R.drawable.aspros_3, R.drawable.aspros_4),
    lore = "El Santo de Géminis de la era de The Lost Canvas. Su ambición lo llevó a la traición, pero su alma buscó la redención en la batalla final contra Mephistopheles.",
    attributes = "Fuerza: S, Agilidad: S, Sabiduría: A, Cosmos: S",
    powers = "Galaxian Explosion, Another Dimension, Arc Impulse.",
    model3D = "aspros3D"
)
