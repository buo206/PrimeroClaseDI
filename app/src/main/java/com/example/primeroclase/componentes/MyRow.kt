package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.w3c.dom.Text

@Composable
fun MyRow(modifier: Modifier = Modifier){
    Row(
        modifier = modifier
            .fillMaxSize()
            .horizontalScroll(state = rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ){
        Ficha("Row 05" , Color.Red)
        Ficha("Row 06" , Color.Blue)
        Ficha("Row 07" , Color.Yellow)
        Ficha("Row 08" , Color.Green)
    }
}

@Composable
fun Ficha(texto:String , color: Color)=
    Box(
        modifier = Modifier
            .width(180.dp)
            .height(100.dp)
            .background(color),
        contentAlignment = Alignment.Center
    ){
        Text(texto , color = if (color==Color.Black) Color.White else Color.Black)
    }
