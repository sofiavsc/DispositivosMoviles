package com.example.moviles.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable

fun Juego2048() {
    Column(
        modifier = Modifier.fillMaxSize()
            .fillMaxWidth()
            .background(Color(0xFFFFFFFF))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Text(
                "2048", fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF28180A)
            )

        }

        Column(
            modifier = Modifier.background(
                Color(0xFFBBADA0),
                RoundedCornerShape(25.dp)
            ).padding(horizontal = 55.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            Text(
                "SCORE",
                fontSize = 20.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFEEE4DA)
            )
            Text("1692", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
    Icon(
        imageVector = Icons.Filled.Dehaze,
        contentDescription = null,
        modifier = Modifier.size(40.dp).padding(5.dp)
    )
}


