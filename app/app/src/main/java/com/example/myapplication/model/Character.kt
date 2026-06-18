package com.example.myapplication.model

import androidx.annotation.DrawableRes
import java.io.Serializable

data class Character(
    val id: Int,
    val name: String,
    val level: String,
    val status: String,
    val origin: String,
    val loyalty: String,
    val specialAttacks: List<String>,
    @DrawableRes val mainImage: Int,
    val gallery: List<Int>,
    val lore: String,
    val attributes: String,
    val powers: String,
    val model3D: String // Nombre del archivo 3D (ej: "saga3D")
) : Serializable
