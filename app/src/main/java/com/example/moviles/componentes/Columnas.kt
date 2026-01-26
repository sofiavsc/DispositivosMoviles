package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.MyTextView
import java.nio.file.WatchEvent

@Preview (showBackground = true)
@Composable

fun Columnas (){
    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier/*fillMaxSize()*/.background(Color.Red).padding(end = 100.dp),
        horizontalAlignment = Alignment.End) {
        MyTextView()
        Text(text = "Hola")
        Spacer(
            modifier = Modifier.height(20.dp)
        )
        Text(text = "Clase")
        Spacer(
            modifier = Modifier.height(20.dp)
        )
        Text(text = "Maestro")
        Spacer(
            modifier = Modifier.height(20.dp)
        )
    }
}
@Preview (showBackground = true)
@Composable
fun Separadores(){
    Column(verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Text(text = "Nombre", modifier = Modifier.fillMaxSize().weight(0.25f))
        HorizontalDivider(thickness = 10.dp, color = Color.Black)
        Text(text = "Telefono", modifier = Modifier.fillMaxSize().weight(0.50f))
        //Text(text = "Nombre")
        Text(text = "Correo", modifier = Modifier.fillMaxSize().weight(0.25f))
        Columnas()

    }
}

