package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview (showBackground = true)
@Composable

fun Cajas () {
    Box(modifier = Modifier.fillMaxSize()) {
        CajaInterna( alineacion = Alignment.TopStart)
        CajaInterna( alineacion = Alignment.BottomEnd)
    }
}


@Composable
fun CajaInterna ( alineacion: Alignment ){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = alineacion)
    {
        Box(modifier = Modifier.size(300.dp)) {
            Text(
                text = "1",
                Modifier.background(color = Color.Red).align(Alignment.TopStart).padding(8.dp),
                color = Color.White
            )
            Text(
                text = "2",
                Modifier.background(color = Color.Blue).align(Alignment.TopCenter).padding(8.dp),
                color = Color.White
            )
            Text(
                text = "3",
                Modifier.background(color = Color.Green).align(Alignment.TopEnd).padding(8.dp),
                color = Color.White
            )
            Text(
                text = "4",
                Modifier.background(color = Color.Yellow).align(Alignment.CenterStart).padding(8.dp)
            )
            Text(
                text = "5",
                Modifier.background(color = Color.LightGray).align(Alignment.Center).padding(8.dp),
                color = Color.White
            )
            Text(
                text = "6",
                Modifier.background(color = Color.Cyan).align(Alignment.CenterEnd).padding(8.dp)
            )
            Text(
                text = "7",
                Modifier.background(color = Color.Blue).align(Alignment.BottomStart).padding(8.dp),
                color = Color.White
            )
            Text(
                text = "8",
                Modifier.background(color = Color.Magenta).align(Alignment.BottomCenter)
                    .padding(8.dp),
                color = Color.White
            )
            Text(
                text = "9",
                Modifier.background(color = Color.DarkGray).align(Alignment.BottomEnd)
                    .padding(8.dp),
                color = Color.White
            )

        }
    }
}