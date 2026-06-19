package com.example.examenp3.model

import java.io.Serializable

data class Character(
    val id: Int,
    val name: String,
    val mainImage: Int,
    val gallery: List<Int>,
    val lore: String,
    val attributes: String,
    val powers: String,
    val status: String,
    val origin: String,
    val loyalty: String,
    val model3D: String,
    val level: String,
    val specialAttacks: List<String>
) : Serializable