package com.example.compose1

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun LoginScreen( padding : PaddingValues, navController: NavController){
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val viewModel : LoginViewModel = hiltViewModel()


   val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val isFormValid by viewModel.isValid.collectAsState(initial = false)
    Column(modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(scrollState),
        verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(R.drawable.ic_welcome),
            contentDescription = "Welcome image"
        )


        Text(
            text = "Welcome Back",
            fontSize = 28.sp,
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = "Login to your account",
            fontSize = 14.sp,
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(12.dp))

        Email(email = email, onValueChange = { viewModel.updateEmail(it)})
       

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(value = password, onValueChange = { viewModel.updatePassword(it) }, label = {
            Text("Password")
        })

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            if (email.isNullOrEmpty()){
                Toast.makeText(context, "Please enter email", Toast.LENGTH_SHORT).show()
            }else {
                navController.navigate(HomePage(email))
            }
        }) {
            Text("Login ")
        }

        Spacer(modifier = Modifier.height(32.dp))

       TextOne(email)

        Text("Don't have an account? Register", modifier = Modifier.clickable {

        })

    }
    
    

}


@Composable
fun Email(email : String, onValueChange : (String) -> Unit){
    OutlinedTextField(value = email, onValueChange = { onValueChange(it)}, label = {
        Text("Email Address")
    })
}

fun onValueChange(p1: () -> String) {}

@Composable
fun TextOne(name: String){
    Text("Forgot Password? $name")
}
