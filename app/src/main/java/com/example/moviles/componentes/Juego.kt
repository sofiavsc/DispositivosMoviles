package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.SwapCalls
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
                    .background(Color(0xFFEDEBE1), RoundedCornerShape(12.dp)).padding(12.dp))
            {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "SCORE", color = Color(0xFF776E65),
                        fontWeight = FontWeight.SemiBold)
                    Text(text = "1692", color = Color(0xFF776E65),
                        fontWeight = FontWeight.ExtraBold)
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(43.dp)
                    .background(Color(0xFFF7F6F2), RoundedCornerShape(16.dp))
                    .border(width = 2.dp, color = Color(0xFFE0DDD6), shape = RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center)
            {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "BEST", color = Color(0xFF776E65),
                        fontWeight = FontWeight.SemiBold)
                    Text(text = "7000", color = Color(0xFF776E65),
                        fontWeight = FontWeight.ExtraBold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        /* Tabla con cuadros */

        Box(
            modifier = Modifier
                .size(320.dp)
                .background(Color(0xFFBBADA0)
                ,RoundedCornerShape(14.dp))
                .padding(8.dp)
        ) {

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("4", Color(0xFFEDE0C8))
                    CajaInterna("32", Color(0xFFF67C5F))
                    CajaInterna("8", Color(0xFFF2B179))
                    CajaInterna("32", Color(0xFFF67C5F))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("16", Color(0xFFF59563))
                    CajaInterna("64", Color(0xFFF65E3B))
                    CajaInterna("4", Color(0xFFEDE0C8))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("2", Color(0xFFEEE4DA))
                    CajaInterna("128", Color(0xFFEDCF72))
                    CajaInterna("64", Color(0xFFF65E3B))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("", Color(0xFFCDC1B4))
                    CajaInterna("8", Color(0xFFF2B179))
                    CajaInterna("", Color(0xFFCDC1B4))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        /* Botones de abajo */

        Box(
            modifier = Modifier
                .background(Color(0xFFEDEBE1),
                    RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                BotonInferior(Icons.Filled.Autorenew)
                BotonInferior(Icons.Filled.SwapCalls)
                BotonInferior(Icons.Filled.GridView)
            }
        }
    }
}


@Composable
fun CajaInterna(texto: String, color: Color) {

    Box(
        modifier = Modifier
            .size(70.dp)
            .background(color,
                RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = texto, fontSize = 22.sp, fontWeight = FontWeight.Bold,
            color = Color(0xFF564739)
        )
    }
}


@Composable
fun BotonInferior(icono: ImageVector) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .background(
                Color(0xFFBBADA0),
                RoundedCornerShape(12.dp)
            ),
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

@Preview (showBackground = true)
@Composable

fun PantallaConGameOver() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 1️⃣ El juego normal
        Juego2048()

    }




}




