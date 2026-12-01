package com.example.rickandmortyapp.data

import com.example.rickandmortyapp.R
import com.example.rickandmortyapp.model.Producto

/**
 * Datos locales para la demo.
 *
 * Más adelante esta lista podría venir de:
 * - una API,
 * - una base de datos,
 * - un Repository,
 * - un ViewModel.
 *
 * Para aprender Estado + Recomposición + Navegación no necesitamos
 * introducir todavía esas capas.
 */
val productosDemo = listOf(
    Producto(
        imagen = R.drawable.rick_sanchez,
        nombre = "Rick Sanchez",
        especie = "Humano",
        descripcion = "Científico interdimensional",
        precio = "12,99 €"
    ),
    Producto(
        imagen = R.drawable.morty_smith,
        nombre = "Morty Smith",
        especie = "Humano",
        descripcion = "Acompañante",
        precio = "9,99 €"
    ),
    Producto(
        imagen = R.drawable.summer_smith,
        nombre = "Summer Smith",
        especie = "Humano",
        descripcion = "Estudiante",
        precio = "9,99 €"
    ),
    Producto(
        imagen = R.drawable.beth_smith,
        nombre = "Beth Smith",
        especie = "Humano",
        descripcion = "Veterinaria",
        precio = "11,99 €"
    ),
    Producto(
        imagen = R.drawable.mr_meeseeks,
        nombre = "Mr. Meeseeks",
        especie = "Ser artificial",
        descripcion = "Existe para ayudar",
        precio = "14,99 €"
    )
)