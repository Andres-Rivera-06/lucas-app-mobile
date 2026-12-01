package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseUserRepositoryImpl
import com.example.lucas.domain.model.User
import com.example.lucas.domain.repository.UserRepository

class LoginUserCase (
    val repository: UserRepository = FirebaseUserRepositoryImpl()
) {

    fun login(
        id: String,
        password: String,
        onSuccess: (User) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (id.isBlank() || password.isBlank()) {
            onFailure(Exception("Documento y contraseña obligatorios"))
            return
        }
        repository.loginUser(id.trim(), password, onSuccess, onFailure)
    }
}