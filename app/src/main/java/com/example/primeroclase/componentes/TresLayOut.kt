package com.example.primeroclase.componentes
import android.R
import android.widget.LinearLayout
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable

fun TresLayOut(modifier : Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(4.dp)
            .border(2.dp , color = Color.Black ),
    ){
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .padding(6.dp)
            .border(2.dp , color = Color.Black )
            .background(Color.Cyan)
        ){
            Text("TextViw")
        }

        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(2f)
            .padding(6.dp)
            .border(2.dp , color = Color.Black )
            .background(Color.Blue)
        ){
            Row(modifier = Modifier
            ){
                Box(
                    modifier = modifier
                        .fillMaxHeight()
                        .weight(1f)
                        .padding(3.dp)
                        .border(2.dp , color = Color.Black )
                        .background(Color.Yellow)
                ){
                    Text("Boton 1")
                }
                Box(
                    modifier = modifier
                        .fillMaxHeight()
                        .weight(1f)
                        .padding(3.dp)
                        .border(2.dp , color = Color.Black )
                        .background(Color.Yellow)
                ){
                    Text("Boton 2")
                }
            }
        }

        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(3f)
            .padding(6.dp)
            .border(2.dp , color = Color.Black )
            .background(Color.Magenta)
        ){
            Text("TextViw2")
        }
    }
}