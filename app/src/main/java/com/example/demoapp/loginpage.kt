package com.example.demoapp
;

import android.content.Intent
import androidx.compose.foundation.layout.fillMaxWidth

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoapp.ui.theme.DemoappTheme

class loginpage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                login()
            }
        }
    }
}

@Composable
fun login(){
    var context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(25.dp)
        .background(Color.Gray),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top ) {
        Text(text = "Login", fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top =10.dp, bottom = 10.dp))

        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") },
            modifier = Modifier.fillMaxWidth().padding(bottom =19.dp))

        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth().padding(bottom =19.dp))

//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceEvenly
//        ) {
//            Button(onClick = {}, modifier = Modifier.height(45.dp)) {
//                Text(text = "Login")
//            }
//            Button(onClick = {}, modifier = Modifier.height(45.dp)) {
//                Text(text = "Sign Up")
//            }
//        }

        Button(onClick = {
            val intent = Intent(context, Dashbrd::class.java)
            intent.putExtra("emailss", email)
            context.startActivity(intent)

            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.fillMaxWidth().padding(20.dp).height(45.dp)) {
            Text(text = "Login")
        }
        Button(onClick = {
            Toast.makeText(context, "Account Created", Toast.LENGTH_SHORT).show()
        }, modifier = Modifier.fillMaxWidth().padding(15.dp).height(45.dp)) {
            Text(text = "Sign Up")
        }



    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview()
{
    DemoappTheme {
        login()
    }

}