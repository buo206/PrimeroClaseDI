package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable

fun CuatroLayOut(modifier : Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
    ){
        Row(modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
        ){
            Box(modifier = Modifier
                .background(Color.Red)

            ){
                Text("Red")
            }
        }

        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .background(Color.Magenta)
        ){
            Text("Violet")
        }
    }
}