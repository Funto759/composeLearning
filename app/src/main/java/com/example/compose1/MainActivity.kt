package com.example.compose1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.compose1.data.provideNavItem
import com.example.compose1.navigation.NavigationGuide
import com.example.compose1.navigation.NavigationScreens
import com.example.compose1.screens.HomePage
import com.example.compose1.screens.LoginScreen
import com.example.compose1.screens.TestScreen
import com.example.compose1.screens.testingUiScreen
import com.example.compose1.ui.theme.Compose1Theme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@OptIn(ExperimentalMaterial3Api::class)
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose1Theme {
                projectScaffold()
            }
        }
    }
}




@ExperimentalMaterial3Api
@Composable
fun projectScaffold(){
    var status by rememberSaveable { mutableStateOf(false) }
    val snackBarHost = remember { SnackbarHostState() }
    val couritineScope = rememberCoroutineScope()
    var startDestination by rememberSaveable { mutableStateOf("LoginPageScreen" ) }
    val navController = rememberNavController()
    Scaffold(modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
//                            modifier = Modifier.navigationBarsPadding(),
                title = {Text(text = "Welcome")},
                navigationIcon = {Icon(Icons.Default.Menu,
                    contentDescription = null,
                    modifier = Modifier.clickable{

                    }
                )},
                actions = {
                    Icon(Icons.Default.PendingActions, contentDescription = null)
                }
            )
        },
        snackbarHost = { SnackbarHost(
            hostState = snackBarHost
        ) },
        bottomBar = {
            if (status){
                NavigationBar {
                    provideNavItem().forEach { item ->
                        NavigationBarItem(
                            modifier = Modifier.navigationBarsPadding(),
                            onClick = {
                                couritineScope.launch {
                                    snackBarHost.showSnackbar("${item.route}")
                                }
                                when(item.route){
                                    "testingUiScreen" -> {
                                        navController.navigate(NavigationScreens.TestPageScreen2)
                                    }
                                    "LoginPageScreen" -> {
                                        navController.navigate(NavigationScreens.LoginPageScreen)
                                    }
                                    "SettingsScreen" -> {
                                        navController.navigate(NavigationScreens.TestPageScreen)
                                    }
                                }

                                startDestination = item.route
                            },
                            icon = {
                                Icon(
                                    imageVector = item.image,
                                    contentDescription = item.name
                                )
                            },
                            label = {
                                Text(text = item.name)
                            },
                            selected = startDestination == item.route,
                        )
                    }

                }
            }
        },
        floatingActionButton = {
            if (status) {
                FloatingActionButton(onClick = {}) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = "favourite"
                    )
                }
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        NavigationGuide(paddingValues = innerPadding, navController = navController, status = status)
    }
}


