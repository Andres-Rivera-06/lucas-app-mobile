package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseUserRepositoryImpl
import com.example.lucas.domain.model.User
import com.example.lucas.domain.repository.UserRepository

class RegisterUserCase(
    val repository: UserRepository = FirebaseUserRepositoryImpl()
) {

    fun register(
        id: String,
        name: String,
        lastname: String,
        password: String,
        onSuccess: (User) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (id.isBlank() || name.isBlank() || lastname.isBlank() || password.isBlank()) {
            onFailure(Exception("Todos los campos son obligatorios"))
            return
        }
        if (!id.trim().all { it.isDigit() }) {
            onFailure(Exception("El documento solo debe tener números"))
            return
        }
        if (password.length < 4) {
            onFailure(Exception("La contraseña debe tener al menos 4 caracteres"))
            return
        }

        val user = User(
            id = id.trim(),
            name = name.trim(),
            lastname = lastname.trim(),
            password = password
        )

        repository.registerUser(user, onSuccess, onFailure)
    }
}