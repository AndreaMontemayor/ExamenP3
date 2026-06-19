package com.example.examenp3.model

import java.io.Serializable

// IA generated: Character data model updated to include modelUrl, phoneNumber and locationUrl for action buttons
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
    val modelUrl: String, // Renamed from model3D as per request
    val mainImage: Int,
    val phoneNumber: String = "555-0123", // IA generated: Default phone number for implicit intents
    val locationUrl: String = "https://maps.app.goo.gl/Z2Z6C6A6", // IA generated: Default location URL
    val model3D: String = "https://modelviewer.dev/shared-assets/models/Astronaut.glb" // IA generated: Default 3D model URL
) 