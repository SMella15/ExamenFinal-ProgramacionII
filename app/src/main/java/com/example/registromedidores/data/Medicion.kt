package com.example.registromedidores.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mediciones")
data class Medicion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipo: String,
    val lectura: Double,
    val fecha: String
)
