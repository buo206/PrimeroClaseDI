package com.example.primeroclase.State

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FloatingActionButtonDefaults.elevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyButton(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxSize()){
        MyButton01()
        MyButton02()
        MyButton03()
    }
}

@Composable
fun MyButton01(){
    Button(onClick ={ Log.i("MyButton01" , "Pulsado")} ,
        modifier = Modifier.width(90.dp) .height(90.dp) ,
        enabled= true ,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Red ,
            contentColor = Color.Green ,
            disabledContentColor = Color.Black,
            disabledContainerColor = Color.Gray
        ),
        border = BorderStroke(5.dp , Color.Yellow) ,
        shape = RoundedCornerShape(100) ,
    ){
        Text("Pulsar Botom")
    }
}

@Composable
fun MyButton02(){
    var venable by rememberSaveable{ mutableStateOf(true) }
    Button(onClick = {
        venable = false
        Log.i("MyButton02" , "Pulsado")
    },
        enabled = venable
    ){
        Text(text = "Disable")

    }
}

@Composable
fun MyButton03(){
    ElevatedButton(onClick = {},
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 10.dp ,
            focusedElevation =   20.dp ,
            hoveredElevation = 30.dp ,
            disabledElevation = 40.dp
        )
    ) {
        Text("ok")
    }
}