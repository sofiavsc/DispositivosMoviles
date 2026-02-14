package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.SwapCalls
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun Juego2048() {

    var tablero by remember { mutableStateOf(Array(4) { Array(4) { 0 } }) }
    var nombre by remember { mutableStateOf("") }
    var gameOver by remember { mutableStateOf(false) }

    val score = tablero.flatten().sum()
    val best = tablero.flatten().maxOrNull() ?: 0

    fun reiniciarJuego() {
        tablero = Array(4) { Array(4) { 0 } }
        gameOver = false
    }

    fun incrementarCelda(i: Int, j: Int) {
        if (gameOver) return

        val actual = tablero[i][j]
        val nuevo = if (actual == 0) 2 else actual * 2

        if (nuevo > 2048) {
            gameOver = true
        } else {
            tablero[i][j] = nuevo
        }

        tablero = tablero.map { it.clone() }.toTypedArray()
    }

    Column(
        modifier = Modifier
            .background(Color(0xFFFAF8EF))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Filled.Dehaze,
                contentDescription = null,
                tint = Color(0xFF412525),
                modifier = Modifier.size(30.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "2048",
                fontSize = 48.sp,
                color = Color(0xFF836D50),
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.weight(1f))

            Icon(
                imageVector = Icons.Filled.Autorenew,
                contentDescription = null,
                tint = Color(0xFF412525),
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth()) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(Color(0xFFEDEBE1), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "SCORE",
                        color = Color(0xFF776E65),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "$score",
                        color = Color(0xFF776E65),
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(43.dp)
                    .background(Color(0xFFF7F6F2), RoundedCornerShape(16.dp))
                    .border(
                        width = 2.dp,
                        color = Color(0xFFE0DDD6),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "BEST",
                        color = Color(0xFF776E65),
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "$best",
                        color = Color(0xFF776E65),
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .size(320.dp)
                .background(Color(0xFFBBADA0), RoundedCornerShape(14.dp))
                .padding(8.dp)
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                for (i in 0..3) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (j in 0..3) {
                            CajaInterna(
                                valor = tablero[i][j],
                                onClick = { incrementarCelda(i, j) }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .background(Color(0xFFEDEBE1), RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                BotonInferior(Icons.Filled.Autorenew)
                BotonInferior(Icons.Filled.SwapCalls)
                BotonInferior(Icons.Filled.GridView)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") }
        )

        if (gameOver) {

            Spacer(modifier = Modifier.height(8.dp))

            Text("$nombre sigue participando")

            Button(onClick = { reiniciarJuego() }) {
                Text("Play Again")
            }
        }
    }
}

@Composable
fun CajaInterna(valor: Int, onClick: () -> Unit) {

    val colores = mapOf(
        0 to Color(0xFFCDC1B4),
        2 to Color(0xFFEEE4DA),
        4 to Color(0xFFEDE0C8),
        8 to Color(0xFFF2B179),
        16 to Color(0xFFF59563),
        32 to Color(0xFFF67C5F),
        64 to Color(0xFFF65E3B),
        128 to Color(0xFFEDCF72),
        256 to Color(0xFFEDCC61),
        512 to Color(0xFFEDC850),
        1024 to Color(0xFFEDC53F),
        2048 to Color(0xFFEDC22E)
    )

    Box(
        modifier = Modifier
            .size(70.dp)
            .background(colores[valor] ?: Color.Black, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (valor != 0) {
            Text(
                text = valor.toString(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF564739)
            )
        }
    }
}

@Composable
fun BotonInferior(icono: ImageVector) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .background(Color(0xFFBBADA0), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(28.dp)
        )
    }
}
