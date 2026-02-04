package com.example.moviles.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirportShuttle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviles.R

@Preview(showBackground = true)
@Composable

fun Imagenes() {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF151B3A))) {
        Image(
            painter = painterResource(R.drawable.red), // Painter se trae la imagen, R.drawable sirve para indicar la ruta
            contentDescription = "Foto de carro de Reb Bull F1",
            modifier = Modifier.width(200.dp).height(250.dp).clip(CircleShape),
            contentScale = ContentScale.FillWidth)
        Icon(painter = painterResource(R.drawable.baseline_commute_24),
            contentDescription = null,
            tint = Color(0xFF673AB7)
        )

        Icon(imageVector = Icons.Filled.AirportShuttle,
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )
    }
}