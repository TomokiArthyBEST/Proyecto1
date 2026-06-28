package com.example.consultoriodental.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dentistas")
data class Dentista(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val correo: String,
    val contrasena: String,
    val especialidad: String
)