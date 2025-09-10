package com.example.petmovilapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")

data class Pet(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val type: String,      // Ej: Perro, Gato
    val breed: String,     // Ej: Labrador, Siames
    val age: Int,
    val ownerId: String    // Usuario dueño de la mascota
)
