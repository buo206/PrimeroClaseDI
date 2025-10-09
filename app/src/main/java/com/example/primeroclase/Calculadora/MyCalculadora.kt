package com.example.primeroclase.Calculadora

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.primeroclase.State.MyText

@Composable
fun MyCalculadora(modifier: Modifier = Modifier){
    var numero1 by rememberSaveable { mutableStateOf("") }
    var numero2 by rememberSaveable { mutableStateOf("") }
    var resultado by rememberSaveable { mutableStateOf("") }
    Column(modifier = modifier.fillMaxSize()){
        MyTextFieldDato("numero 1", numero1) { numero1 = it }
        MyTextFieldDato("numero 2", numero2) { numero2 = it }
        Row(modifier= Modifier.fillMaxWidth()
        ){
            MyButton02("+"){
                val num1 = numero1.toDoubleOrNull() ?: 0.0
                val num2 = numero2.toDoubleOrNull() ?: 0.0
                resultado = (num1 + num2).toString()
            }
            MyButton02("-"){
                val num1 = numero1.toDoubleOrNull() ?: 0.0
                val num2 = numero2.toDoubleOrNull() ?: 0.0
                resultado = (num1 - num2).toString()
            }
            MyButton02("*"){
                val num1 = numero1.toDoubleOrNull() ?: 0.0
                val num2 = numero2.toDoubleOrNull() ?: 0.0
                resultado = (num1 * num2).toString()
            }
            MyButton02("/"){
                val num1 = numero1.toDoubleOrNull() ?: 0.0
                val num2 = numero2.toDoubleOrNull() ?: 0.0
                resultado = (num1 / num2).toString()
            }
        }
        Box(modifier = Modifier.padding(20.dp).background(Color.Green)){
            Text(text = "Resultado es = $resultado")
        }
    }
}

@Composable
fun MyTextFieldDato(nombre: String, value: String, onValueChange: (String) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "Introducir Dato $nombre",
            modifier = Modifier.padding(end = 10.dp)
        )
        TextField(
            value = value,
            onValueChange ={
                /*nuevoText ->
                val limpio = nuevoTexto.filter{it.isDigit() || it =='.'}
                onValueChange(limpio)}
                 */
                onValueChange(it)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
    }
}


@Composable
fun Operacion(operacion : String , enable : Boolean = true , onClick: () -> Unit){
    Button(enabled = enable,
        onClick={onClick()}
    ){

    }
}
/* pa llamarlo
*   Operacion("Sumar" ){
*       //a y b son los text field previamente decalrado y resultado una var
*       resultado = a.toInt() + b.toInt()
* }
* */
@Composable
fun MyButton02(signo : String , onClick: () -> Unit){
    Button(
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Text(text = signo)
    }
}