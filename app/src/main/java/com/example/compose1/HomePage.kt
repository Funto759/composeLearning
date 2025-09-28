package com.example.compose1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController


@Composable
fun HomePage(navController: NavController, name : String, paddingValues: PaddingValues){

    Column(modifier = Modifier.padding(paddingValues)) {
        Text("name: $name")
    }

}