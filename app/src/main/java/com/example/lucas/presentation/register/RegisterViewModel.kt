package com.example.lucas.presentation.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.User
import com.example.lucas.domain.usecase.RegisterUserCase

class RegisterViewModel : ViewModel() {

    val registerUserCase by lazy { RegisterUserCase() }

    var id by mutableStateOf("")
    var name by mutableStateOf("")
    var lastname by mutableStateOf("")
    var password by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)
    var user by mutableStateOf<User?>(null)

    fun register() {
        if (isLoading) return
        isLoading = true
        error = null

        registerUserCase.register(id, name, lastname, password,
            onSuccess = {
                user = it
                isLoading = false
            },
            onFailure = {
                error = it.message
                isLoading = false
            }
        )
    }
}