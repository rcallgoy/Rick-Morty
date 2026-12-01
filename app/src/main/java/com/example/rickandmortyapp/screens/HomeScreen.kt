package com.example.rickandmortyapp.screens

import androidx.compose.runtime.Composable
import com.example.rickandmortyapp.PantallaInicio

@Composable
fun HomeScreen(
    cantidadCarrito: Int,
    onVerProductos: () -> Unit
) {
    PantallaInicio(onComenzarClick = onVerProductos)
}