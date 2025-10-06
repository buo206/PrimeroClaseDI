package com.example.primeroclase.State

import android.R.attr.visible
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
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
    var password by rememberSaveable{mutableStateOf("")}
    Column(modifier = modifier){
        MyTextFieldDato()
        MyTextFieldDato2(dato2){dato2 = it}
        MyPassword(password){password = it}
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


@Composable
fun MyPassword(password : String , onValueChange: (String) -> Unit){
    var visible by rememberSaveable { mutableStateOf(false) }
    OutlinedTextField(
        password, onValueChange = { onValueChange(it) },
        singleLine = true,
        label = { Text("Contraseña") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        visualTransformation = if (visible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        trailingIcon = {

            val image = if (visible) {
                Icons.Filled.Visibility
            } else {
                Icons.Filled.VisibilityOff
            }

            val description = if (visible) "Ocultar contraseña" else "Mostrar contraseña"

            IconButton(onClick = { visible = !visible }) {
                Icon(imageVector = image, contentDescription = description)
            }

        }


    )
}