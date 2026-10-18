package com.example.lemonadeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonadeapp.ui.theme.LemonadeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppUI(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppUI(modifier: Modifier= Modifier){

    val imageResources = mutableListOf<Int>(
        R.drawable.lemon_tree,
        R.drawable.lemon_squeeze,
        R.drawable.lemon_drink,
        R.drawable.lemon_restart
    )
    val imageDescription = mutableListOf<Int>(
        R.string.lemon_tree_description,
        R.string.lemon_description,
        R.string.lemon_drink_description,
        R.string.lemon_glass_description
        )

    var phase by remember { mutableStateOf(0) }
    if (phase >3){
        phase = 0
    }

    var initialSqueezeValue = (2..4).random()

    var randomSqueeze by remember {mutableStateOf(initialSqueezeValue)}
    var clicks by remember {mutableStateOf(0)}

    var imageResource = painterResource(when(phase){
        0->R.drawable.lemon_tree
        1->R.drawable.lemon_squeeze
        2->R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    })

    Text(
        text = "Lemonade",
        fontSize = 40.sp,
        textAlign = TextAlign.Center,
        lineHeight = 80.sp,
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF176))
    )

    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = imageResource,
                contentDescription = null,
                modifier = modifier.size(210.dp)
            )
            Button(
                modifier = Modifier.size(230.dp).alpha(0.3f),
                onClick = {
                    if (phase == 1) {
                        if (clicks == 0) {
                            randomSqueeze = (2..4).random()
                        }
                        clicks++
                        if (clicks == randomSqueeze) {
                            clicks = 0
                            phase++
                        }
                    } else {
                        phase++
                    }
                },
                shape = RoundedCornerShape(40.dp)

            ) {}
        }

        Spacer(
            modifier.height(5.dp)
        )

        Text(
            text = stringResource(imageDescription[phase]),
            fontSize = 20.sp
        )

    }

}