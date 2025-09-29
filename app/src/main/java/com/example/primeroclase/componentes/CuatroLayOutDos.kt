package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun CuatroLayOutDos(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val (cianBox , turquesaBox , azulBox , naranjaBox , negraBox) = createRefs()
        val barreraBottom = createBottomBarrier(cianBox , turquesaBox , azulBox)
        Box(modifier = Modifier
            .background(Color.Cyan)
            .constrainAs(cianBox){
                top.linkTo(parent.top , margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(turquesaBox.start)
                height = Dimension.value(120.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Magenta)
            .constrainAs(turquesaBox){
                top.linkTo(parent.top , margin = 16.dp)
                start.linkTo(cianBox.end , margin = 12.dp)
                end.linkTo(azulBox.start , margin = 12.dp)
                height = Dimension.value(180.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Blue)
            .constrainAs(azulBox){
                top.linkTo(parent.top , margin = 16.dp)
                start.linkTo(turquesaBox.end)
                end.linkTo(parent.end)
                height = Dimension.value(120.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Red)
            .constrainAs(naranjaBox){
                top.linkTo(barreraBottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                height = Dimension.value(48.dp)
                width = Dimension.value(200.dp)
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Black)
            .constrainAs(negraBox){
                top.linkTo(barreraBottom , margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                height = Dimension.value(48.dp)
                width = Dimension.fillToConstraints
            }
        ){}
    }
}