package com.example.examenp3.model

import java.io.Serializable

data class Character(
    val id: Int,
    val name: String,
    val level: String,
    val status: String,
    val origin: String,
    val loyalty: String,
    val specialAttacks: List<String>,
    val gallery: List<Int>,
    val lore: String,
    val attributes: String,
    val powers: String,
    val model3D: String,
    val mainImage: Int
) : Serializable
