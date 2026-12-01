package com.example.rickandmortyapp.model

import androidx.annotation.DrawableRes

/**
 * Modelos de la pestaña Perfil.
 *
 * Solo describen la información; no contienen nada de interfaz
 * (ni colores, ni iconos de Compose).
 */

/** Datos básicos del usuario que se muestran en la cabecera. */
data class Usuario(
    val nombre: String,
    val email: String,
    @DrawableRes val avatar: Int,
)

/** Cifras de la tarjeta de estadísticas. */
data class EstadisticasPerfil(
    val pedidos: Int,
    val favoritos: Int,
    val puntos: Int,
)

/**
 * Secciones del perfil. Cada una es independiente para poder
 * darle su propia funcionalidad más adelante.
 */
enum class TipoOpcionPerfil {
    PEDIDOS,
    FAVORITOS,
    DIRECCIONES,
    METODOS_PAGO,
    AJUSTES,
}

/** Una fila del menú de perfil. El icono lo decide la vista según el [tipo]. */
data class OpcionPerfil(
    val tipo: TipoOpcionPerfil,
    val titulo: String,
    val subtitulo: String,
)
