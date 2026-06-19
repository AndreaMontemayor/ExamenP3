package com.example.examenp3.characters.saga

import com.example.examenp3.R
import com.example.examenp3.model.Character

val SagaData = Character(
    id = 0,
    name = "Saga",
    level = "Caballero de Oro (Élite)",
    status = "Fallecido / Resucitado",
    origin = "Saint Seiya (Original)",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Genma Ken"),
    mainImage = R.drawable.saga, // Usará saga.jpg automáticamente
    gallery = listOf(R.drawable.saga1, R.drawable.saga2, R.drawable.saga3, R.drawable.saga4),
    lore = "El Santo de Oro de Géminis, conocido como uno de los más poderosos de su generación. Posee una personalidad dual que lo llevó a usurpar el trono del Patriarca.",
    attributes = "Fuerza: 10, Agilidad: 9, Sabiduría: 7, Cosmos: Infinito",
    powers = "Control mental, manipulación del espacio y dimensiones.",
    modelUrl = TODO(),
    phoneNumber = TODO(),
    locationUrl = TODO(),
    model3D = TODO(),
)
