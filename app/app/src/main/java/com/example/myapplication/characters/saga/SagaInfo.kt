package com.example.myapplication.characters.saga

import com.example.myapplication.R
import com.example.myapplication.model.Character

val SagaData = Character(
    id = 0,
    name = "Saga",
    level = "Caballero de Oro (Élite)",
    status = "Fallecido / Resucitado",
    origin = "Saint Seiya (Original)",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Genma Ken"),
    mainImage = R.drawable.saga,
    gallery = listOf(R.drawable.saga_1, R.drawable.saga_2, R.drawable.saga_3, R.drawable.saga_4),
    lore = "El Santo de Oro de Géminis, conocido como uno de los más poderosos de su generación. Posee una personalidad dual que lo llevó a usurpar el trono del Patriarca.",
    attributes = "Fuerza: 10, Agilidad: 9, Sabiduría: 7, Cosmos: Infinito",
    powers = "Control mental, manipulación del espacio y dimensiones.",
    model3D = "https://modelviewer.dev/shared-assets/models/Astronaut.glb"
)
