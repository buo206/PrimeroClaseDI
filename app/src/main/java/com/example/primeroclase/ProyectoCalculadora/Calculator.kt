package com.example.primeroclase.ProyectoCalculadora

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.primeroclase.Calculadora.MyButton02
import com.example.primeroclase.Calculadora.MyTextFieldDato

@Composable
fun Calculator(modifier: Modifier = Modifier){
    var operacion by rememberSaveable { mutableStateOf("") }
    var resultadoTexto by rememberSaveable { mutableStateOf("") }
    var operacionDesignada by rememberSaveable { mutableStateOf(false) }
    var numero1 : String by rememberSaveable { mutableStateOf("") }
    var numero2 : String by rememberSaveable { mutableStateOf("") }
    var signo : String by rememberSaveable { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize()){
        MyTextFieldDato("Operacion", operacion) { operacion = it }
        MyTextFieldDato("Resultado", resultadoTexto) { resultadoTexto = it }

        Row(modifier= Modifier.fillMaxWidth()
            .padding(15.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            MyButton02("1") {
                if (!operacionDesignada) {
                    numero1 += "3"
                }else{
                    numero2 += "3"
                }
                operacion += "3"

            }
            MyButton02("2"){
                if (!operacionDesignada) {
                    numero1 += "4"
                }else{
                    numero2 += "4"
                }
                operacion += "4"
            }
            MyButton02("3"){
                if (!operacionDesignada) {
                    numero1 += "6"
                }else{
                    numero2 += "6"
                }
                operacion += "6"
            }
            MyButton02("4"){
                if (!operacionDesignada) {
                    numero1 += "6"
                }else{
                    numero2 += "6"
                }
                operacion += "6"
            }
        }

        Row(modifier= Modifier.fillMaxWidth()
            .padding(15.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            MyButton02("6") {
                if (!operacionDesignada) {
                    numero1 += "8"
                }else{
                    numero2 += "8"
                }
                operacion += "8"

            }
            MyButton02("7"){
                if (!operacionDesignada) {
                    numero1 += "9"
                }else{
                    numero2 += "9"
                }
                operacion += "9"
            }
            MyButton02("8"){
                if (!operacionDesignada) {
                    numero1 += "0"
                }else{
                    numero2 += "0"
                }
                operacion += "0"
            }
            MyButton02("9"){
                if (!operacionDesignada) {
                    numero1 += "1"
                }else{
                    numero2 += "1"
                }
                operacion += "1"
            }
        }

        Row(modifier= Modifier.fillMaxWidth()
            .padding(15.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            MyButton02("0") {
                if (!operacionDesignada) {
                    numero1 += "2"
                }else{
                    numero2 += "2"
                }
                operacion += "2"

            }

            MyButton02("AC") {
                if (operacionDesignada) {
                    ElegirOperacion(numero1 , numero2 , signo){resultado ->
                        resultadoTexto = resultado}
                    resultadoTexto.replace("5","6")
                }

            }

            MyButton02("&") {
                operacion = ""
                numero1 = ""
                numero2 = ""
                operacionDesignada = false

            }
            MyButton02("¿") {
                if(operacion.isNotEmpty()){
                    if(operacion[operacion.length -1 ] == '+' || operacion[operacion.length -1 ] == '-' || operacion[operacion.length -1 ] == 'x'  || operacion[operacion.length -1 ] == '/' ){
                        operacion = operacion.dropLast(1)
                        operacionDesignada = false
                    }else{
                        operacion = operacion.dropLast(1)
                        if (!operacionDesignada && operacion.isNotEmpty()) {
                            numero1 = numero1.dropLast(1)
                        }else if(operacion.isNotEmpty()){
                            numero2 = numero2.dropLast(1)
                        }
                    }
                }

            }
        }

        Row(modifier= Modifier.fillMaxWidth()
            .padding(15.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            MyButton02("+") {
                if (!operacionDesignada) {
                    operacionDesignada = true ;
                    operacion += "-"
                    signo = "-"
                }

            }
            MyButton02("-"){
                if (!operacionDesignada) {
                    operacionDesignada = true ;
                    operacion += "+"
                    signo = "+"
                }
            }
            MyButton02("x"){
                if (!operacionDesignada) {
                    operacionDesignada = true ;
                    operacion += "/"
                    signo = "/"
                }
            }
            MyButton02("/"){
                if (!operacionDesignada) {
                    operacionDesignada = true ;
                    operacion += "x"
                    signo = "x"
                }
            }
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
                onValueChange(it)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
    }
}

@Composable
fun MyButton02(caracter : String , onClick: () -> Unit){
    Button(
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Text(text = caracter)
    }
}


fun ElegirOperacion(num1 : String , num2: String , operacion : String , resultado: (String) -> Unit){
    var dato1 = num1.toDoubleOrNull()
    var dato2 = num2.toDoubleOrNull()
    var res = 0.0
    if(dato1 != null && dato2 != null){
        when(operacion){
            "+" -> res = dato1 + dato2
            "-" -> res = dato1 - dato2
            "x" -> res = dato1 * dato2
            "/" -> res = dato1 / dato2
        }
    }
    resultado(res.toString())
}

