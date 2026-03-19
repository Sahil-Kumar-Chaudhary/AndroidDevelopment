package com.example.demoapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult

import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoapp.ui.theme.DemoappTheme


class navvconn : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                AppsNav()
            }
        }
    }
}

@Composable
fun AppsNav() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "home",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("home") {
            HomeScreen(onSendClick = { text ->
                nav.navigate("detail/$text")
            })
        }

        composable("detail/{textValue}") { backStack ->
            val textValue = backStack.arguments?.getString("textValue") ?: ""
            DetailScreen(
                textValue = textValue,
                onBackClick = { nav.popBackStack() }
            )
        }
    }
}

@Composable
fun HomeScreenn(onSendClick: (String) -> Unit) {

    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter any text") },
            modifier = Modifier.fillMaxWidth().padding(20.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            onSendClick(input)
        }) {
            Text("Send to Next Screen")
        }
    }
}

@Composable
fun DetailScreenn(textValue: String, onBackClick: () -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Received: $textValue"

        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { onBackClick() }) {
            Text("Back")
        }
    }
}




@Preview(showBackground = true, name = "Home Screen")
@Composable
fun HomeScreenPrevieww() {
    DemoappTheme {
        HomeScreenn(onSendClick = {})
    }
}

@Preview(showBackground = true, name = "Detail Screen")
@Composable
fun DetailScreenPrevieww() {
    DemoappTheme {
        DetailScreenn(textValue = "Hello from Preview!", onBackClick = {})
    }
}

