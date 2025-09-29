package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun UnoLayOutDos(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier){
        val(boxRed , boxBlue , boxGreen , boxYellow)=createRefs()
        Box(modifier = Modifier
            .background(Color.Red)
            .fillMaxWidth()
            .height(80.dp)
            .constrainAs(boxRed){
                top.linkTo(parent.top)
                end.linkTo(parent.end)
                start.linkTo(parent.start)
            }
        ){}
        Box(modifier = Modifier
            .background(Color.Blue)
            .width(120.dp)
            .height(120.dp)
            .constrainAs(boxBlue){
                top.linkTo(boxRed.bottom)
                start.linkTo(parent.start)
            }
        ){}
        Box(modifier = Modifier
            .background(Color.Green)
            .width(120.dp)
            .height(120.dp)
            .constrainAs(boxGreen){
                top.linkTo(boxRed.bottom)
                end.linkTo(parent.end)
            }
        ){}
        Box(modifier = Modifier
            .background(Color.Yellow)
            .height(120.dp)
            .constrainAs(boxYellow){
                top.linkTo(boxRed.bottom)
                end.linkTo(boxGreen.start)
                start.linkTo(boxBlue.end)
                bottom.linkTo(parent.bottom)
                width= Dimension.fillToConstraints
            }
        ){}
    }
}