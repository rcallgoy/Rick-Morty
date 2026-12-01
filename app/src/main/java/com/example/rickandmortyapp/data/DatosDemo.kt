package com.example.rickandmortyapp.data

import com.example.rickandmortyapp.R
import com.example.rickandmortyapp.model.EstadisticasPerfil
import com.example.rickandmortyapp.model.OpcionPerfil
import com.example.rickandmortyapp.model.Producto
import com.example.rickandmortyapp.model.TipoOpcionPerfil
import com.example.rickandmortyapp.model.Usuario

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


/**
 * Datos locales del perfil (antes estaban escritos dentro de PantallaPerfil).
 */
val usuarioDemo = Usuario(
    nombre = "Morty Smith",
    email = "morty@citadel.com",
    avatar = R.drawable.morty_smith
)

val estadisticasDemo = EstadisticasPerfil(
    pedidos = 12,
    favoritos = 5,
    puntos = 340
)

val opcionesPerfilDemo = listOf(
    OpcionPerfil(TipoOpcionPerfil.PEDIDOS, "Mis pedidos", "Consulta tus compras"),
    OpcionPerfil(TipoOpcionPerfil.FAVORITOS, "Favoritos", "Personajes guardados"),
    OpcionPerfil(TipoOpcionPerfil.DIRECCIONES, "Direcciones", "Tierra C-137"),
    OpcionPerfil(TipoOpcionPerfil.METODOS_PAGO, "Metodos de pago", "Tarjeta acabada en 4242"),
    OpcionPerfil(TipoOpcionPerfil.AJUSTES, "Ajustes", "Notificaciones y privacidad"),
)
