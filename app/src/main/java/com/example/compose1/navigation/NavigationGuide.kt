package com.example.compose1.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.compose1.screens.HomePage
import com.example.compose1.screens.LoginScreen
import com.example.compose1.screens.TestScreen
import com.example.compose1.screens.testingUiScreen
import kotlinx.serialization.Serializable

@Composable
fun NavigationGuide(navController: NavHostController, modifier: Modifier = Modifier,paddingValues: PaddingValues,status: Boolean) {
    NavHost(navController = navController, startDestination = if (!status)NavigationScreens.LoginPageScreen else NavigationScreens.TestPageScreen2, builder = {
        composable<NavigationScreens.TestPageScreen2>{
            testingUiScreen()
        }
        composable<NavigationScreens.TestPageScreen>{
            TestScreen()
        }
        composable<NavigationScreens.LoginPageScreen>{
            LoginScreen(navController = navController, padding = paddingValues)
        }
        composable<NavigationScreens.HomePageScreen>{
            val args = it.toRoute<NavigationScreens.HomePageScreen>()
            HomePage(navController, args.name, paddingValues)
        }

    })

}


sealed class NavigationScreens(){
    @Serializable
    object LoginPageScreen : NavigationScreens()


    @Serializable
    object TestPageScreen : NavigationScreens()

    @Serializable
    object TestPageScreen2 : NavigationScreens()


    @Serializable
    data class HomePageScreen(val name: String) : NavigationScreens()

}