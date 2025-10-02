package com.example.primeroclase.State

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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

@Composable
fun MyTextFieldParent(modifier : Modifier = Modifier){
    var dato2 by rememberSaveable{mutableStateOf("")}
    Column(modifier = modifier){
        MyTextFieldDato()
        MyTextFieldDato2(dato2){dato2 = it}
    }
}



@Composable
fun MyTextFieldDato2(dato2: String, onValueChange: (String) -> Unit) {
    TextField(
        value = dato2,
        onValueChange = { onValueChange(it) },
        label = { Text("Introducir dato") }
    )
}


@Composable
fun MyTextFieldDato() {
    var dato by rememberSaveable { mutableStateOf("") }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "Introducir Dato",
            modifier = Modifier.padding(end = 10.dp)
        )
        TextField(
            value = dato,
            onValueChange = { dato = it },
            placeholder = { MyText(dato, modifier = Modifier) }
        )
    }
}
