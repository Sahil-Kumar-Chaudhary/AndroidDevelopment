package com.example.demoapp

import android.R.attr.navigationIcon
import android.content.Context
import android.net.http.SslCertificate.restoreState
import android.net.http.SslCertificate.saveState
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.demoapp.ui.theme.DemoappTheme
import kotlinx.coroutines.launch


class Bottomnav : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoappTheme {
                Snakkkbar()

            }
        }
    }
}

data class ButtonItems(val route: String, val icon: ImageVector, val label:String)
@Composable
fun BottomNav(){
    val nav=rememberNavController()
    val items=listOf(
        ButtonItems("Home", Icons.Default.Home,"Home") ,
        ButtonItems("Search", Icons.Default.Search,"Search") ,
        ButtonItems("Profile", Icons.Default.Person,"Profile"))


    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentRoute = nav.currentBackStackEntryAsState().value?.destination?.route
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            nav.navigate(item.route) {
                                popUpTo(nav.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = "") },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) {}



    NavHost(
        navController = nav,
        startDestination = "home"
    ){
        composable("home"){home()}
        composable("search"){search()}
        composable("profile"){profile()}
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Topbb(){
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        Toast.makeText(
                            context, "Back clicked",
                            Toast.LENGTH_SHORT
                        ).show()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },

                title = {
                    Text(
                        text = "Scaffold Demo",
                        color = Color.White
                    )
                },
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(
                            context, "Home clicked",
                            Toast.LENGTH_SHORT
                        ).show()
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Home,
                            contentDescription = "Home",
                            tint = Color.Red
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Back Icon")
            Text("Home Icon")
        }
    }
}

@Composable
fun Snakkkbar(){
    val snakbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val Context = LocalContext.current

    Scaffold(snackbarHost = {SnackbarHost(snakbarHostState)}) {
        padding ->
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center ){

            Button(onClick = {
                scope.launch {
                    val result = snakbarHostState.showSnackbar(
                        message = "ITem deleted",
                        actionLabel = "UNDO",
                        duration = SnackbarDuration.Short
                    )
                    if(result == SnackbarResult.ActionPerformed){
                        Toast.makeText(Context, "Undo Clicked", Toast.LENGTH_SHORT).show()
                    }
                }
            }) { }
        }
    }



}




@Composable
fun home(){
    Text("Home")
}

@Composable
fun search(
){
    Text("Search")
}

@Composable
fun profile(){
    Text("Profile")
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview6() {
        Snakkkbar()
}