package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun TresLayOutDos(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val (MoradaBox , GrisBox , AmarillaBox , AzulBox) = createRefs()

        Box(modifier = Modifier
            .background(Color.Magenta)
            .constrainAs(MoradaBox){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(parent.bottom)
                height = Dimension.value(200.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Gray)
            .constrainAs(GrisBox){
                top.linkTo(MoradaBox.bottom  , margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(AmarillaBox.start)
                bottom.linkTo(parent.bottom)
                height = Dimension.fillToConstraints
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Yellow)
            .constrainAs(AmarillaBox){
                top.linkTo(MoradaBox.bottom , margin = 16.dp)
                start.linkTo(GrisBox.end)
                end.linkTo(AzulBox.start)
                bottom.linkTo(parent.bottom)
                height = Dimension.fillToConstraints
                width = Dimension.fillToConstraints
            }
        ){}
        Box(modifier = Modifier
            .background(Color.Blue)
            .constrainAs(AzulBox){
                top.linkTo(MoradaBox.bottom , margin = 16.dp)
                start.linkTo(AmarillaBox.end)
                end.linkTo(parent.end)
                bottom.linkTo(parent.bottom)
                height = Dimension.fillToConstraints
                width = Dimension.fillToConstraints
            }
        ){}
    }
}

