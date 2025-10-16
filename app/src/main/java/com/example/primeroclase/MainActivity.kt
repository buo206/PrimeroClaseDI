package com.example.primeroclase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.primeroclase.Calculadora.MyCalculadora
import com.example.primeroclase.ProyectoCalculadora.Calculator
import com.example.primeroclase.State.MyButton
import com.example.primeroclase.State.MyButton01
import com.example.primeroclase.State.MyState
import com.example.primeroclase.State.MyState2
import com.example.primeroclase.State.MyText
import com.example.primeroclase.State.MyTextFieldParent
import com.example.primeroclase.componentes.CincoLayOutDos
import com.example.primeroclase.componentes.ConstraintChain
import com.example.primeroclase.componentes.CuatroLayOut
import com.example.primeroclase.componentes.CuatroLayOutDos
import com.example.primeroclase.componentes.DosLayOut
import com.example.primeroclase.componentes.DosLayOutDos
import com.example.primeroclase.componentes.MyBox
import com.example.primeroclase.componentes.MyColumm
import com.example.primeroclase.componentes.MyComplents
import com.example.primeroclase.componentes.MyConstraintBarrier
import com.example.primeroclase.componentes.MyConstraintGuide
import com.example.primeroclase.componentes.MyContraint
import com.example.primeroclase.componentes.MyRow
import com.example.primeroclase.componentes.TresLayOut
import com.example.primeroclase.componentes.TresLayOutDos
import com.example.primeroclase.componentes.UnoLayOut
import com.example.primeroclase.componentes.UnoLayOutDos
import com.example.primeroclase.ui.theme.PrimeroClaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeroClaseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    //MyBox(modifier)
    //MyColumm(modifier)
    //MyRow(modifier)
    //UnoLayOut(modifier)
    //DosLayOut(modifier)
    //TresLayOut(modifier)
    //CuatroLayOut(modifier)
    //MyContraint(modifier)
    //MyConstraintBarrier(modifier)
    //MyConstraintGuide(modifier)
    //ConstraintChain(modifier)
    //UnoLayOutDos(modifier)
    //DosLayOutDos(modifier)
    //TresLayOutDos(modifier)
    //CuatroLayOutDos(modifier)
    //CincoLayOutDos(modifier)
    //MyState(modifier)
    //MyState2(modifier)
    //MyText(modifier = modifier)
    //MyTextFieldParent(modifier)
    //MyButton(modifier)
    //MyCalculadora(modifier)
    Calculator(modifier)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PrimeroClaseTheme {
        Greeting("Android")
    }
}