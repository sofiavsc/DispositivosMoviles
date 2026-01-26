package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview (showBackground = true)
@Composable

fun Filas() {

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        Text("uno")
        VerticalDivider()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            { }
            Text("dos")
            Text("cuatro")
            Text("cinco")
            Text("seis")
        }
        Column() {
            Text("tres")
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Spacer(modifier = Modifier.width(0.dp))
                Column() { }
                Row {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .background(Color.Red)
                    )

                }
                Spacer(modifier = Modifier.width(8.dp))

                Row {
                    Box(
                        modifier = Modifier
                            .width(60.dp)
                            .height(30.dp)
                            .background(Color.Blue)

                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Spacer(modifier = Modifier.width(0.dp))
                        Column() { }
                        Row {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .background(Color.Red)
                            )

                        }
                        Spacer(modifier = Modifier.width(8.dp))

                        Row {
                            Box(
                                modifier = Modifier
                                    .width(60.dp)
                                    .height(30.dp)
                                    .background(Color.Blue)

                            )
                        }
                    }
                }
            }
        }
    }
}
