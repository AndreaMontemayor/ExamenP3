package com.example.examenp3.model

import java.io.Serializable

data class Character(
    val id: Int,
    val name: String,
    val zodiacSign: String,
    val age: String,
    val armor: String,
    val mainImage: Int,
    val gallery: List<Int>,
    val lore: String,
    val attributes: String,
    val powers: String,
    val status: String,
    val origin: String,
    val loyalty: String,
    val level: String,
    val specialAttacks: List<String>,
    val funFacts: String,
    val additionalInfo: String,
    val phoneNumber: String = "555123456",
    val mapLocation: String = "https://maps.app.goo.gl/vG9rZzW8"
) : Serializable
