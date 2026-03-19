package com.example.demoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoapp.ui.theme.DemoappTheme

class progesslevel : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                LinearProgressBar()
            }
        }
    }
}

@Composable
fun CircularProgressBarEx() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize(),
    ){
        CircularProgressIndicator(
            modifier = Modifier.size(80.dp),
            strokeWidth = 7.dp
        )

    }
}

@Composable
fun LinearProgressBar() {
    var progress by remember { mutableStateOf(0.0f) }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            progress += 0.1f
            if (progress >= 1.0f) {
                progress = 0.0f
            }
        }){
            Text("Increase Progress")
        }

    }
}

@Composable
fun IndeterminateProgressBar() {
    LinearProgressIndicator(
        modifier = Modifier.fillMaxWidth().padding(16.dp).statusBarsPadding()
    )
}




@Preview(showBackground = true)
@Composable
fun GreetingPreview10() {
    DemoappTheme {
        //        CircularProgressBarEx()
        //        LinearProgressBar()
        IndeterminateProgressBar()

    }
}