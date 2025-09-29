package com.example.compose1

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine

class LoginViewModel : ViewModel() {


    private val _email = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    val email : StateFlow<String>  = _email
    val password : StateFlow<String>  = _password



    fun updateEmail(newEmail : String){
        _email.value = newEmail
    }
    fun updatePassword(newPassword : String){
        _password.value = newPassword

    }

    val isValid = combine(email,password){e,p ->
        e.isNotEmpty() && p.isNotEmpty()
    }





}