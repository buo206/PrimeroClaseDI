package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyComplents(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
    ){
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Red)
        ){
            Text(text = "COl01")
        }

        Box(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth()
        ){
            Row(
                modifier = modifier.fillMaxSize()){
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.Black)
                ){}
                Column(
                    Modifier.weight(2f)
                        .fillMaxHeight()
                ){
                    Box(Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color.Green)
                    ){}
                    Box(Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color.Gray)
                    ){}
                }

            }

        }
        Box(
            modifier = Modifier
                .weight(1f)
                .width(300.dp)
                .background(Color.Yellow)
        ){
            Text(text = "COl01")
        }
    }
}