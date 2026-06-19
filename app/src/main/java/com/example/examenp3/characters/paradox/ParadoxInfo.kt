package com.example.examenp3.characters.paradox

import com.example.examenp3.R
import com.example.examenp3.model.Character

val ParadoxData = Character(
    id = 2,
    name = "Paradox",
    zodiacSign = "Géminis",
    age = "Unknown",
    armor = "Armadura de Oro de Géminis (Omega)",
    level = "Caballero de Oro (Omega)",
    status = "Desconocido",
    origin = "Saint Seiya Omega",
    loyalty = "Pallas / Atenea",
    specialAttacks = listOf("Crossroad Mirage", "Final Destiny", "Scarlet Janus"),
    mainImage = R.drawable.paradox,
    gallery = listOf(
        R.drawable.paradox1,
        R.drawable.paradox2,
        R.drawable.paradox3,
        R.drawable.paradox4
    ),
    lore = "La primera mujer Santo de Géminis en la era de Omega. Su amor obsesivo y su odio extremo reflejan la dualidad de su constelación.",
    attributes = "Fuerza: B, Agilidad: A, Sabiduría: A, Cosmos: S",
    powers = "Crossroad Mirage, Final Destiny, Scarlet Janus.",
    funFacts = "Es la hermana gemela mayor de Integra.",
    additionalInfo = "Se convirtió en Palasiana después de ser derrotada por Integra."
)
