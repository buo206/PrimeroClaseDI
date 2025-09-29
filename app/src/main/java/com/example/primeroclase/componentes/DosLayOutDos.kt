package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun DosLayOutDos(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = Modifier.fillMaxSize()){
        val (boxA, boxB ,boxC,boxD,boxE,boxF) = createRefs();
        val verticalUno = createGuidelineFromStart(0.33f)
        val verticalDos = createGuidelineFromStart(0.66f)
        val BoxMargin = 12.dp

        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxA){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(verticalUno , margin = BoxMargin)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}
        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxB){
                top.linkTo(parent.top)
                start.linkTo(verticalUno , margin = BoxMargin)
                end.linkTo(verticalDos , margin = BoxMargin)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}
        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxC){
                top.linkTo(parent.top)
                start.linkTo(verticalDos , margin = BoxMargin)
                end.linkTo(parent.end)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}

        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxD){
                top.linkTo(boxA.bottom , margin = BoxMargin)
                start.linkTo(parent.start)
                end.linkTo(verticalUno , margin = BoxMargin)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}

        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxE){
                top.linkTo(boxB.bottom , margin = BoxMargin)
                start.linkTo(verticalUno , margin = BoxMargin)
                end.linkTo(verticalDos , margin = BoxMargin)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}

        Box(modifier = modifier
            .background(Color.Red)
            .constrainAs(boxF){
                top.linkTo(boxC.bottom , margin = BoxMargin)
                start.linkTo(verticalDos, margin = BoxMargin)
                end.linkTo(parent.end)
                width= Dimension.fillToConstraints
                height = Dimension.value(100.dp)
            }
        ){}
    }
}