package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester.Companion.createRefs
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun MyContraint(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val(box1 , box2 , box3 , box4 , box5)=createRefs()
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Gray)
            .constrainAs(box1){
                bottom.linkTo(box5.top)
                end.linkTo(box5.start)
            //end.linkTo(parent.end)
            //que el final de este se linke a el pinal de la pantlla
            }
        )
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Red)
            .constrainAs(box2){
                start.linkTo(box5.end)
                top.linkTo(box5.bottom)

            }
        )
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Blue)
            .constrainAs(box3){
                bottom.linkTo(box5.top)
                start.linkTo(box5.end)

            }
        )
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Green)
            .constrainAs(box4){
                top.linkTo(box5.bottom)
                end.linkTo(box5.start)
            }
        )
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Yellow)
            .constrainAs(box5){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.end)
            }
        )
    }

}

@Composable
fun MyConstraintGuide(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier){
        val boxRed = createRef()
        val topGuide = createGuidelineFromTop(0.1f)
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Red)
            .constrainAs(boxRed){
                top.linkTo(topGuide)
            }
        ){}
    }
}

@Composable
fun MyConstraintBarrier(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier){
        val (boxRed  , boxBlue , boxGreen)= createRefs()
        val barrier = createEndBarrier(boxRed , boxBlue)
        val barrier2 = createBottomBarrier(boxRed , boxBlue)
        Box(modifier = Modifier
            .size(200.dp)
            .background(Color.Red)
            .constrainAs(boxRed){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        ){}

        Box(modifier = Modifier
            .size(100.dp)
            .background(Color.Blue)
            .constrainAs(boxBlue){
                top.linkTo(boxRed.bottom)
                start.linkTo(boxRed.start)
            }
        ){}

        Box(modifier = Modifier
            .size(100.dp)
            .background(Color.Green)
            .constrainAs(boxGreen){
                start.linkTo(barrier)
                bottom.linkTo(barrier2)
            }
        ){}
    }
}

@Composable
fun ConstraintChain(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val (boxRed , boxBlue , boxGreen) = createRefs()
        Box(Modifier
            .background(Color.Red)
            .constrainAs(boxRed){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                //top.linkTo(parent.top)
                //bottom.linkTo(boxBlue.top)
                width= Dimension.fillToConstraints
                height= Dimension.value(80.dp)
            }
        ){}
        Box(Modifier
            .background(Color.Blue)
            .constrainAs(boxBlue){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                //top.linkTo(boxRed.bottom)
                //bottom.linkTo(boxGreen.top)
                width= Dimension.fillToConstraints
                height= Dimension.value(80.dp)
            }
        ){

        }
        Box(Modifier
            .background(Color.Green)
            .constrainAs(boxGreen){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                //top.linkTo(boxBlue.bottom)
                //bottom.linkTo(parent.bottom)
                width= Dimension.fillToConstraints
                height= Dimension.value(80.dp)
            }
        ){

        }

        createVerticalChain(
            boxRed,boxBlue,boxGreen,
            chainStyle = ChainStyle.Packed
        )
    }
}