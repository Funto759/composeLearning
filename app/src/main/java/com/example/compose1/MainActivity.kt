package com.example.compose1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.compose1.screens.HomePage
import com.example.compose1.screens.LoginScreen
import com.example.compose1.ui.theme.Compose1Theme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.Serializable

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = LoginPageScreen, builder = {
                        composable<LoginPageScreen>{
                            LoginScreen(navController = navController, padding = innerPadding)
                        }
                        composable<HomePageScreen>{
                            val args = it.toRoute<HomePageScreen>()
                            HomePage(navController, args.name, innerPadding)
                        }

                    })
                }
            }
        }
    }
}


@Serializable
object LoginPageScreen


@Serializable
data class HomePageScreen(val name: String){

}
