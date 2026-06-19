package com.example.examenp3.characters.saga

import com.example.examenp3.R
import com.example.examenp3.model.Character

val SagaData = Character(
    id = 0,
    name = "Saga",
    zodiacSign = "Géminis",
    age = "28 años",
    armor = "Armadura de Oro de Géminis",
    level = "Caballero de Oro (Élite)",
    status = "Fallecido / Resucitado",
    origin = "Santuario, Grecia",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Another Dimension", "Genma Ken"),
    mainImage = R.drawable.saga,
    gallery = listOf(R.drawable.saga1, R.drawable.saga2, R.drawable.saga3, R.drawable.saga4),
    lore = "El Santo de Oro de Géminis, conocido como uno de los más poderosos de su generación. Posee una personalidad dual que lo llevó a usurpar el trono del Patriarca.",
    attributes = "Fuerza: 10, Agilidad: 9, Sabiduría: 7, Cosmos: Infinito",
    powers = "Control mental, manipulación del espacio y dimensiones.",
    funFacts = "Gobernó el Santuario durante 13 años fingiendo ser el Patriarca Shion.",
    additionalInfo = "Su lado maligno fue purificado por la luz del escudo de Atenea.",
    phoneNumber = "555123456",
    mapLocation = "https://maps.app.goo.gl/vG9rZzW8"
)
