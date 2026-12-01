package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseUserRepositoryImpl
import com.example.lucas.domain.model.User
import com.example.lucas.domain.repository.UserRepository

class GetUserCase(
    val repository: UserRepository = FirebaseUserRepositoryImpl()
) {

    fun getUser(
        id: String,
        onSuccess: (User) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (id.isBlank()) {
            onFailure(Exception("id obligatorio"))
            return
        }
        repository.getUser(
            id.trim(),
            onSuccess = { user ->
                if (user != null) {
                    onSuccess(user)
                } else {
                    onFailure(Exception("Usuario no encontrado"))
                }
            },
            onFailure = onFailure
        )
    }
}
