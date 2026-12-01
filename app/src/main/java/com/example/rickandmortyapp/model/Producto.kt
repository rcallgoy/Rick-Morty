package com.example.rickandmortyapp.model

import androidx.annotation.DrawableRes

data class Producto(
    /// Documenta que este Int tiene que ser un recurso de imagen
    @DrawableRes val imagen: Int,
    val nombre: String,
    val especie: String,
    val descripcion: String,
    val precio: String,
)