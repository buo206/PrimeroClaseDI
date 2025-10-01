package com.example.primeroclase.State

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
fun MyText(text : String ="Texto" , modifier: Modifier = Modifier){
    Column(modifier = modifier){
        Text("\n")
        Text( text = text , color = Color.Red)
        Text("Tamaño", fontSize = 30.sp)
        Text("Estilo", fontStyle = FontStyle.Italic)
        Text("Grosor", fontWeight = FontWeight.W900)
        Text("Interlineado", letterSpacing = 10.sp)
        Text("Decoracion", textDecoration = TextDecoration.Underline)

        Text("Decoracion" , textDecoration = TextDecoration.combine(
            listOf(TextDecoration.LineThrough , TextDecoration.Underline)
        ))

        Text("lineacion", modifier = Modifier
            .fillMaxWidth()
            .background(Color.Green),
            textAlign = TextAlign.Center
        )
    }
}