package com.example.primeroclase.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun CincoLayOutDos(modifier: Modifier = Modifier){
    ConstraintLayout(modifier = modifier.fillMaxSize()){
        val verticalUno = createGuidelineFromStart(0.40f)
        val verticalDos = createGuidelineFromStart(0.70f)
        val horizontalUno = createGuidelineFromTop(0.3f)
        val (
            cabecera, boxAzul, boxCyan, boxVerdeClaro, boxVerdeOscuro, boxVerde,
            boxAmarilla, franjaRoja, footerBox1, footerBox2, footerBox3,
        ) = createRefs()
        val bodyBarrier = createBottomBarrier(boxCyan, boxVerdeClaro)
        createVerticalChain(boxAzul, boxCyan, chainStyle = ChainStyle.Packed)
        createHorizontalChain(footerBox1, footerBox2, footerBox3, chainStyle = ChainStyle.Packed)

        Box(modifier = modifier
            .background(Color.Magenta)
            .constrainAs(cabecera) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(horizontalUno)
                height = Dimension.fillToConstraints
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Blue)
            .constrainAs(boxAzul) {
                top.linkTo(cabecera.bottom)
                start.linkTo(parent.start)
                end.linkTo(verticalUno)
                bottom.linkTo(boxCyan.top, margin = 12.dp)
                height = Dimension.value(120.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = modifier
            .background(Color.Cyan)
            .constrainAs(boxCyan) {
                top.linkTo(boxAzul.bottom)
                start.linkTo(parent.start)
                end.linkTo(verticalUno)
                bottom.linkTo(parent.bottom)
                height = Dimension.value(180.dp)
                width = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color(0xFF006400)) // Verde Oscuro
            .constrainAs(boxVerdeOscuro) {
                top.linkTo(cabecera.bottom)
                bottom.linkTo(boxVerde.top)
                start.linkTo(verticalUno)
                end.linkTo(verticalDos)
                width = Dimension.value(100.dp)
                height = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Green)
            .constrainAs(boxVerde) {
                top.linkTo(boxVerdeOscuro.bottom)
                bottom.linkTo(boxVerdeClaro.top, margin = 12.dp)
                start.linkTo(verticalUno)
                end.linkTo(verticalDos)
                width = Dimension.value(100.dp)
                height = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color(0xFF90EE90)) // Verde Claro
            .constrainAs(boxVerdeClaro) {
                top.linkTo(boxVerde.bottom)
                bottom.linkTo(franjaRoja.top, margin = 12.dp) // Limita con la franja roja
                start.linkTo(verticalUno)
                end.linkTo(verticalDos)
                width = Dimension.value(100.dp)
                height = Dimension.fillToConstraints
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Yellow)
            .constrainAs(boxAmarilla) {
                top.linkTo(horizontalUno) // Empieza en el 30%
                bottom.linkTo(franjaRoja.top, margin = 12.dp) // Evita chocar con la franja
                start.linkTo(verticalDos)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
                height = Dimension.value(50.dp)
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Red)
            .constrainAs(franjaRoja) {
                // Se ancla a la barrera con un margen superior
                top.linkTo(bodyBarrier, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.value(300.dp)
                height = Dimension.value(40.dp)
            }
        ){}

        Box(modifier = Modifier
            .background(Color.Gray)
            .constrainAs(footerBox1) {
                bottom.linkTo(parent.bottom) // Pegado al fondo
                start.linkTo(parent.start) // Referencia para la cadena
                end.linkTo(footerBox2.start) // Referencia para la cadena
                width = Dimension.value(56.dp)
                height = Dimension.value(56.dp)
            }
        ){}

        Box(modifier = Modifier
            .background(Color.LightGray)
            .constrainAs(footerBox2) {
                bottom.linkTo(parent.bottom)
                start.linkTo(footerBox1.end)
                end.linkTo(footerBox3.start)
                width = Dimension.value(56.dp)
                height = Dimension.value(56.dp)
            }
        ){}

        Box(modifier = Modifier
            .background(Color.DarkGray)
            .constrainAs(footerBox3) {
                bottom.linkTo(parent.bottom)
                start.linkTo(footerBox2.end)
                end.linkTo(parent.end) // Referencia para la cadena
                width = Dimension.value(56.dp)
                height = Dimension.value(56.dp)
            }
        ){}
    }
}