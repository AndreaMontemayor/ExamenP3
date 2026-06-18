package com.example.myapplication.characters.kanon

import com.example.myapplication.R
import com.example.myapplication.model.Character

val KanonData = Character(
    id = 1,
    name = "Kanon",
    level = "General Marino / Caballero de Oro",
    status = "Fallecido / Redimido",
    origin = "Saint Seiya (Original)",
    loyalty = "Atenea",
    specialAttacks = listOf("Galaxian Explosion", "Golden Triangle", "Genma Ken"),
    mainImage = R.drawable.kanon,
    gallery = listOf(R.drawable.kanon_1, R.drawable.kanon_2, R.drawable.kanon_3, R.drawable.kanon_4),
    lore = "Hermano gemelo de Saga. Tras ser encerrado en Cabo Sunión, despertó a Poseidón y más tarde se redimió como Santo de Géminis en la guerra contra Hades.",
    attributes = "Fuerza: A, Agilidad: S, Sabiduría: B, Cosmos: S",
    powers = "Manipulación de ilusiones y dimensiones marinas.",
    model3D = "https://modelviewer.dev/shared-assets/models/Astronaut.glb"
)
