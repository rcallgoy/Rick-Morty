package com.example.rickandmortyapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rickandmortyapp.ui.theme.NeonAmarillo
import com.example.rickandmortyapp.ui.theme.NeonCian
import com.example.rickandmortyapp.ui.theme.NeonFondo
import com.example.rickandmortyapp.ui.theme.NeonFondoTarjeta
import com.example.rickandmortyapp.ui.theme.NeonMagenta
import com.example.rickandmortyapp.ui.theme.NeonRojo
import com.example.rickandmortyapp.ui.theme.NeonTextoSecundario
import com.example.rickandmortyapp.ui.theme.NeonVerde
import com.example.rickandmortyapp.ui.theme.NeonVioleta
import com.example.rickandmortyapp.data.estadisticasDemo
import com.example.rickandmortyapp.data.opcionesPerfilDemo
import com.example.rickandmortyapp.data.usuarioDemo
import com.example.rickandmortyapp.model.EstadisticasPerfil
import com.example.rickandmortyapp.model.OpcionPerfil
import com.example.rickandmortyapp.model.TipoOpcionPerfil
import com.example.rickandmortyapp.model.Usuario

/// COLORES DE LA PANTALLA DE PERFIL (paleta neón)
private val FondoPerfil = NeonFondo
private val TarjetaPerfil = NeonFondoTarjeta
private val DivisorPerfil = Color(0xFF2A2450)

/// Texto con halo luminoso
private fun estiloNeon(color: Color, tamano: Int, peso: FontWeight = FontWeight.Bold) = TextStyle(
    color = color,
    fontSize = tamano.sp,
    fontWeight = peso,
    shadow = Shadow(color = color, offset = Offset.Zero, blurRadius = 18f)
)

/// ICONO Y COLOR DE CADA SECCIÓN (decisión visual, por eso vive en la vista y no en el modelo)
private fun TipoOpcionPerfil.icono(): ImageVector = when (this) {
    TipoOpcionPerfil.PEDIDOS -> Icons.Default.ShoppingBag
    TipoOpcionPerfil.FAVORITOS -> Icons.Default.Favorite
    TipoOpcionPerfil.DIRECCIONES -> Icons.Default.LocationOn
    TipoOpcionPerfil.METODOS_PAGO -> Icons.Default.CreditCard
    TipoOpcionPerfil.AJUSTES -> Icons.Default.Settings
}

private fun TipoOpcionPerfil.acento(): Color = when (this) {
    TipoOpcionPerfil.PEDIDOS -> NeonCian
    TipoOpcionPerfil.FAVORITOS -> NeonMagenta
    TipoOpcionPerfil.DIRECCIONES -> NeonVerde
    TipoOpcionPerfil.METODOS_PAGO -> NeonAmarillo
    TipoOpcionPerfil.AJUSTES -> NeonVioleta
}

/// PANTALLA DE PERFIL (vista sin estado: recibe los datos y emite eventos)
@Composable
fun PantallaPerfil(
    usuario: Usuario,
    estadisticas: EstadisticasPerfil,
    opciones: List<OpcionPerfil>,
    onOpcionClick: (TipoOpcionPerfil) -> Unit = {},
    onEditarFotoClick: () -> Unit = {},
    onCerrarSesionClick: () -> Unit = {},
) {
    // Column con scroll por si el contenido no cabe en pantallas pequeñas
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoPerfil)
            .verticalScroll(rememberScrollState())
    ) {
        // 1. Cabecera con degradado, avatar y nombre
        CabeceraPerfil(
            usuario = usuario,
            onEditarFotoClick = onEditarFotoClick
        )

        // 2. Tarjeta con estadísticas (se monta un poco sobre la cabecera)
        TarjetaEstadisticas(
            estadisticas = estadisticas,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-36).dp)
        )

        // 3. Lista de opciones del perfil
        MenuOpcionesPerfil(
            opciones = opciones,
            onOpcionClick = onOpcionClick,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-20).dp)
        )

        // 4. Botón de cerrar sesión
        BotonCerrarSesion(onClick = onCerrarSesionClick)

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantallaPerfil() {
    PantallaPerfil(
        usuario = usuarioDemo,
        estadisticas = estadisticasDemo,
        opciones = opcionesPerfilDemo
    )
}

@Composable
fun CabeceraPerfil(
    usuario: Usuario,
    onEditarFotoClick: () -> Unit,
) {
    val formaCabecera = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(20.dp, formaCabecera, ambientColor = NeonMagenta, spotColor = NeonMagenta)
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF2A0845), Color(0xFF6A0DAD), Color(0xFF0B3D91))
                ),
                // Solo redondeamos las esquinas de abajo
                shape = formaCabecera
            )
            .border(
                width = 2.dp,
                brush = Brush.horizontalGradient(listOf(NeonMagenta, NeonCian, NeonVerde)),
                shape = formaCabecera
            )
            .statusBarsPadding()
            .padding(top = 24.dp, bottom = 60.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título de la sección
            Text(
                text = "Mi perfil",
                style = estiloNeon(NeonCian, 16, FontWeight.Medium)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Avatar con botón de editar en la esquina
            Box {
                Image(
                    painter = painterResource(id = usuario.avatar),
                    contentDescription = "Foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(110.dp)
                        .shadow(24.dp, CircleShape, ambientColor = NeonVerde, spotColor = NeonVerde)
                        .clip(CircleShape)
                        .border(
                            width = 4.dp,
                            brush = Brush.sweepGradient(
                                listOf(NeonVerde, NeonCian, NeonMagenta, NeonVerde)
                            ),
                            shape = CircleShape
                        )
                        .background(NeonFondoTarjeta)
                )

                // Pequeño círculo con el icono de editar
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .align(Alignment.BottomEnd)
                        .shadow(10.dp, CircleShape, ambientColor = NeonVerde, spotColor = NeonVerde)
                        .clip(CircleShape)
                        .background(NeonVerde)
                        .clickable { onEditarFotoClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar foto",
                        tint = NeonFondo,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nombre del usuario
            Text(
                text = usuario.nombre,
                style = estiloNeon(Color.White, 26).copy(
                    shadow = Shadow(NeonMagenta, Offset.Zero, 24f)
                )
            )

            // Correo del usuario
            Text(
                text = usuario.email,
                color = NeonTextoSecundario,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun TarjetaEstadisticas(
    estadisticas: EstadisticasPerfil,
    modifier: Modifier = Modifier,
) {
    val forma = RoundedCornerShape(20.dp)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, forma, ambientColor = NeonCian, spotColor = NeonCian)
            .border(
                width = 1.5.dp,
                brush = Brush.horizontalGradient(listOf(NeonCian, NeonMagenta, NeonVerde)),
                shape = forma
            ),
        shape = forma,
        colors = CardDefaults.cardColors(containerColor = TarjetaPerfil)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DatoEstadistica(valor = estadisticas.pedidos.toString(), etiqueta = "Pedidos", color = NeonCian)
            SeparadorVertical()
            DatoEstadistica(valor = estadisticas.favoritos.toString(), etiqueta = "Favoritos", color = NeonMagenta)
            SeparadorVertical()
            DatoEstadistica(valor = estadisticas.puntos.toString(), etiqueta = "Puntos", color = NeonVerde)
        }
    }
}

@Composable
fun DatoEstadistica(valor: String, etiqueta: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = valor,
            style = estiloNeon(color, 22)
        )
        Text(
            text = etiqueta,
            color = NeonTextoSecundario,
            fontSize = 13.sp
        )
    }
}

@Composable
fun SeparadorVertical() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(36.dp)
            .background(DivisorPerfil)
    )
}

@Composable
fun MenuOpcionesPerfil(
    opciones: List<OpcionPerfil>,
    onOpcionClick: (TipoOpcionPerfil) -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(20.dp)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, NeonVioleta.copy(alpha = 0.6f), forma),
        shape = forma,
        colors = CardDefaults.cardColors(containerColor = TarjetaPerfil)
    ) {
        // Recorremos las opciones y ponemos una línea entre cada una
        opciones.forEachIndexed { indice, opcion ->
            FilaOpcionPerfil(
                opcion = opcion,
                onClick = { onOpcionClick(opcion.tipo) }
            )

            if (indice < opciones.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(start = 72.dp, end = 16.dp),
                    color = DivisorPerfil
                )
            }
        }
    }
}

@Composable
fun FilaOpcionPerfil(opcion: OpcionPerfil, onClick: () -> Unit) {
    val acento = opcion.tipo.acento()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icono dentro de un cuadrado redondeado con el color de la sección
        Box(
            modifier = Modifier
                .size(40.dp)
                .shadow(10.dp, RoundedCornerShape(12.dp), ambientColor = acento, spotColor = acento)
                .clip(RoundedCornerShape(12.dp))
                .background(acento.copy(alpha = 0.18f))
                .border(1.dp, acento, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = opcion.tipo.icono(),
                contentDescription = opcion.titulo,
                tint = acento
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Título y subtítulo
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = opcion.titulo,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = opcion.subtitulo,
                color = NeonTextoSecundario,
                fontSize = 13.sp
            )
        }

        // Flecha a la derecha
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = acento
        )
    }
}

@Composable
fun BotonCerrarSesion(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(52.dp)
            .shadow(14.dp, RoundedCornerShape(50), ambientColor = NeonRojo, spotColor = NeonRojo),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.5.dp, NeonRojo),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = TarjetaPerfil,
            contentColor = NeonRojo
        )
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.Logout,
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Cerrar sesion",
            style = estiloNeon(NeonRojo, 16)
        )
    }
}
