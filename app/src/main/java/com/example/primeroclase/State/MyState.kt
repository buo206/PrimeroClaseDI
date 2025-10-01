package com.example.primeroclase.State

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MyState(modifier: Modifier = Modifier){
    var number by rememberSaveable { mutableStateOf(1) }
    // el remember solo hace que al girar la pnatlla no se guarde el valor
    Text("pulsar $number",
        modifier = modifier.clickable{number += 1})
        //clickable{number = number.toInt().inc().toString()})
}

@Composable
fun MyState2(modifier: Modifier = Modifier){
    var number by rememberSaveable { mutableStateOf(1) }
    Column(modifier = Modifier. padding(20.dp)) {
        MyStae2_1(number, onClick = {number += 1})
        MyStae2_1(number, onClick = {
            if(number >5){
                number *= 2
            }
        })
    }
}
@Composable
fun MyStae2_1(number: Int,onClick:()-> Unit ={}){
    Text(text = "Pulsar $number" , modifier = Modifier
        .clickable{
            onClick()
        })
}

