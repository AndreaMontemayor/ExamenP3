package com.example.myapplication.characters.deimos

import com.example.myapplication.R
import com.example.myapplication.model.Character

val DeimosData = Character(
    id = 7,
    name = "Deimos",
    level = "Dios del Terror (Era de Ares)",
    status = "Activo",
    origin = "Saintia Sho / Mitología",
    loyalty = "Ares",
    specialAttacks = listOf("Terror Phantasm", "Dread Wave", "Nightmare Strike"),
    mainImage = R.drawable.deimos,
    gallery = listOf(R.drawable.deimos_1, R.drawable.deimos_2, R.drawable.deimos_3, R.drawable.deimos_4),
    lore = "La personificación del terror y compañero de Ares. En el universo de los Caballeros, su presencia en el campo de batalla debilita la voluntad de sus oponentes.",
    attributes = "Fuerza: A, Agilidad: S, Sabiduría: C, Cosmos: A",
    powers = "Terror Phantasm, Dread Wave.",
    model3D = "deimos3D"
)
