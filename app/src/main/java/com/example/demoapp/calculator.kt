package com.example.demoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.demoapp.ui.theme.DemoappTheme

class calculator : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                Calculator()
            }
        }
    }
}

@Composable
fun Calculator() {
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = input,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
        )
        Spacer(modifier = Modifier.height(16.dp))
        val buttonModifier = Modifier
            .weight(1f)
            .padding(4.dp)
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { input += "7" }, modifier = buttonModifier) { Text("7") }
            Button(onClick = { input += "8" }, modifier = buttonModifier) { Text("8") }
            Button(onClick = { input += "9" }, modifier = buttonModifier) { Text("9") }
            Button(onClick = { input += "/" }, modifier = buttonModifier) { Text("/") }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { input += "4" }, modifier = buttonModifier) { Text("4") }
            Button(onClick = { input += "5" }, modifier = buttonModifier) { Text("5") }
            Button(onClick = { input += "6" }, modifier = buttonModifier) { Text("6") }
            Button(onClick = { input += "*" }, modifier = buttonModifier) { Text("*") }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { input += "1" }, modifier = buttonModifier) { Text("1") }
            Button(onClick = { input += "2" }, modifier = buttonModifier) { Text("2") }
            Button(onClick = { input += "3" }, modifier = buttonModifier) { Text("3") }
            Button(onClick = { input += "-" }, modifier = buttonModifier) { Text("-") }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { input += "0" }, modifier = buttonModifier) { Text("0") }
            Button(onClick = { input = "" }, modifier = buttonModifier) { Text("C") }
            Button(onClick = {

            }, modifier = buttonModifier) { Text("=") }
            Button(onClick = { input += "+" }, modifier = buttonModifier) { Text("+") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    DemoappTheme {
        Calculator()
    }
}