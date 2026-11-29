package com.example.lucas.domain.repository

import com.example.lucas.domain.model.User

interface UserRepository {

    fun getUser(id: String, onSuccess: (User?) -> Unit, onFailure: (Exception) -> Unit)
    fun addUser(user: User, onSuccess: () -> Unit, onFailure: (Exception) -> Unit)

}