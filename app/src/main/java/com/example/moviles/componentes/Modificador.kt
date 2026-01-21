package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviles.ui.theme.colorazul //Como lo mande a color.kt hay que importarlo con Import Property


@Preview(showBackground = true)
@Composable

fun Modificador (){
    Text("Hola Jacobo",
        modifier = Modifier.fillMaxHeight()
            .background(Color(0xFFFDFDFD)) // colores mas especificos se usa Color((0xFFFFFFFF)) (se usan 8 F's)
            .padding(40.dp)
            // .background(Color.Blue)
            .padding(top = 80.dp) // Para saber cuanto espacio guardara con top, start donde inician a escribir
            /* .alpha(0.5f) // Transparencia 0 transparente 1 opaco
            .blur(0.8.dp) // Difuminado, a mayor o menor valor es como se vera afectado
            .border(2.dp, Color.Black) // Crea un borde segun sea necesario
            .shadow(elevation = 20.dp) */ // Sombrea el texto
            .rotate(0f),
            color = colorazul, fontSize = 20.sp // rota el texto segun sean los grados
    )
}
