package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun UnoLayOut(modifier: Modifier = Modifier){
    Row( modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),

    ){
        Box(
            modifier = Modifier
                .background(Color.Magenta)
                .width(70.dp)
                .height(80.dp),
            contentAlignment = Alignment.Center
        ){
            Text("View")
        }
        Box(
            modifier = Modifier
                .background(Color.Magenta)
                .width(45.dp)
                .height(180.dp),
            contentAlignment = Alignment.Center
        ){
            Text("View")
        }
        Box(
            modifier = Modifier
                .background(Color.Magenta)
                .width(60.dp)
                .height(110.dp),
            contentAlignment = Alignment.Center
        ){
            Text("View")
        }
    }
}