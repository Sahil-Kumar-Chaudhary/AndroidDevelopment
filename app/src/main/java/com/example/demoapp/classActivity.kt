package com.example.demoapp

import android.content.Intent
import android.content.Intent.ACTION_SENDTO
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoapp.ui.theme.DemoappTheme

class classActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                foms()
            }
        }
    }
}

@Composable
fun foms() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(25.dp)
            .background(Color.Gray),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Button(onClick = {
//            Toast.makeText(context, "Google", Toast.LENGTH_SHORT).show()
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://www.google.com")
            }
            context.startActivity(intent)
        }) {
            Text("Google")
        }
        Button(onClick = {
//            Toast.makeText(context, "Dial", Toast.LENGTH_SHORT).show()
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+91")
            }
            context.startActivity(intent)
        }) {
            Text("Open dial pad")



        }
        Button(onClick = {
//            Toast.makeText(context, "Dial", Toast.LENGTH_SHORT).show()
            val intent = Intent(Intent.ACTION_PICK).apply {
                type = "image/*"
            }
            context.startActivity(intent)
        }) {
            Text("Gallery")
        }

        Button(onClick = {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            context.startActivity(intent)
        }) {
            Text("Camera")
        }

        Button(onClick = {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "document/pdf"
            }
            context.startActivity(intent)

        }) {
            Text("Open Document")
        }
        Button(onClick = {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_SUBJECT,"Test Email")
                putExtra(Intent.EXTRA_TEXT,"This is a test Email")

            }
            context.startActivity(intent)
        }) {
            Text("Send Email")
        }
        Button(onClick = {
            val intent = Intent(Intent.ACTION_SEND).apply{
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT,"Sharing text"+ "Using implicit intent")
            }
            context.startActivity(Intent.createChooser(intent,"Share Via"))
        }){
            Text("Message")
        }


    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    DemoappTheme {
        foms()
    }
}
