package com.example.laboratorio4

data class Mascota(
    val nombre: String,
    val raza: String,
    val imagenResId: Int,
    var adoptada: Boolean = false
)
