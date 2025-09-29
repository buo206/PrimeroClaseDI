package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable

fun DosLayOut(modifier : Modifier = Modifier){
    Row(
        modifier = modifier
            .fillMaxWidth()
    ){
        Column(
            modifier = Modifier
                .weight(1f)
                .width(0.dp)
                .fillMaxHeight()
        ){
            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Blue)
            ){
                Text("Indigo" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Red)
            ){
                Text("Orange" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Gray)
            ){
                Text("Gray" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Yellow)
            ){
                Text("Amber" , color = Color.White)
            }
        }
        //--------------------
        Column(
            modifier = Modifier
                .weight(1f)
                .width(0.dp)
                .fillMaxHeight()
        ){
            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Magenta)
            ){
                Text("Pink" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Green)
            ){
                Text("Green" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Cyan)
            ){
                Text("Cyan" , color = Color.White)
            }

            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.LightGray)
            ){
                Text("Brown" , color = Color.White)
            }
        }
    }
}