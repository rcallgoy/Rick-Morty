package com.example.rickandmortyapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Pantalla de INICIO (solo diseño, sin navegación ni lógica).
 */
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun InicioScreen() {
    // Box permite apilar elementos uno encima de otro
    Box(modifier = Modifier.fillMaxSize()) {

        // ===== 1. IMAGEN DE FONDO =====
        // Cámbiala por la tuya (por ejemplo R.drawable.fondo_rick_morty)
        Image(
            painter = painterResource(id = R.drawable.rick_sanchez),
            contentDescription = "Fondo de Rick & Morty",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // ===== 2. CAPA OSCURA (para que se lea el texto) =====
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xCC0A1A33), // arriba oscuro
                            Color.Transparent, // centro limpio
                            Color(0xDD000000)  // abajo oscuro
                        )
                    )
                )
        )

        // ===== 3. TÍTULO =====
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Rick & Morty",
                color = Color(0xFF97CE4C), // verde portal
                fontSize = 46.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                style = TextStyle(
                    shadow = Shadow(
                        color = Color(0xFF0A1A33),
                        offset = Offset(4f, 4f),
                        blurRadius = 8f
                    )
                )
            )
        }

        // ===== 4. BOTÓN COMENZAR (abajo en el centro) =====
        Button(
            onClick = { }, // Solo diseño: todavía no hace nada
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 48.dp)
                .width(220.dp)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF19C463),
                contentColor = Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
        ) {
            Text(
                text = "Comenzar",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
