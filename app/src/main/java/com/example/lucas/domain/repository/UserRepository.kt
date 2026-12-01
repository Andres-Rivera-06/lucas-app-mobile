package com.example.lucas.domain.repository

import com.example.lucas.domain.model.User

interface UserRepository {

    fun getUser(id: String, onSuccess: (User?) -> Unit, onFailure: (Exception) -> Unit)
    fun loginUser(id: String, password: String, onSuccess: (User) -> Unit, onFailure: (Exception) -> Unit)
    fun registerUser(user: User, onSuccess: (User) -> Unit, onFailure: (Exception) -> Unit)

}