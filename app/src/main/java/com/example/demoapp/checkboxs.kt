package com.example.demoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoapp.ui.theme.DemoappTheme

class checkboxs : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                check()
            }
        }
    }
}

@Composable
fun check() {
    var comtext = LocalContext.current
    var opt1 by remember { mutableStateOf(false) }
    var opt2 by remember { mutableStateOf(false) }

    Row(modifier = Modifier.fillMaxSize()){
        Checkbox(opt1, onCheckedChange = {opt1 = it})
        Text(text = "Option 1", Modifier.padding(10.dp))
    }



}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    DemoappTheme {
        check()

    }
}