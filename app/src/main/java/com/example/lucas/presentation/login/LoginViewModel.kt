package com.example.lucas.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.User
import com.example.lucas.domain.usecase.LoginUserCase

class LoginViewModel : ViewModel() {

    private val loginUserCase by lazy { LoginUserCase() }

    var id by mutableStateOf("")
    var password by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)
    var user by mutableStateOf<User?>(null)

    fun login() {
        if (isLoading) return
        isLoading = true
        error = null

        loginUserCase.login(id, password,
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