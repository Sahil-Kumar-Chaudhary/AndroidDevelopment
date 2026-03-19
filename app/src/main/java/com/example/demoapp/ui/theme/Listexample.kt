package com.example.demoapp.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demoapp.ui.theme.ui.theme.DemoappTheme
class Listexample : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                horizontallist()
            }
        }
    }
}

@Composable
fun Listn(){
    val items = listOf("A","B","C","D","AA","BB","CC","DD","AAA","BBB","CCC","DDD","AAAAA","BBBBB","CCCC","DDDDD")

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.Blue).padding(16.dp)
    ) {
        items(items) { item ->
            Card(
                modifier = Modifier.fillMaxSize().padding(8.dp)
            ) {
                Text(text = item, modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun horizontallist(){
    val a = listOf("java","kotlin","c","c++","python","javascript","compose","android","flutter","swift")

    LazyRow(
        modifier = Modifier.fillMaxSize().background(Color.Blue).padding(16.dp)
    ){
        items(a){item->
            Card(
                modifier = Modifier.padding(3.dp).size(80.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ){
                Box(contentAlignment = Alignment.Center){
//                    Text(text = a,fontSize = 20.sp)
                }
            }

            }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DemoappTheme {
        horizontallist()
    }
}
