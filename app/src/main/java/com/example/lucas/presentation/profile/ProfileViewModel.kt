package com.example.lucas.presentation.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.model.User
import com.example.lucas.domain.usecase.GetAccountByUserIdCase
import com.example.lucas.domain.usecase.GetUserCase

class ProfileViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    private val getUserCase by lazy { GetUserCase() }
    private val getAccountByUserIdCase by lazy { GetAccountByUserIdCase() }

    val userId: String = checkNotNull(savedStateHandle["userId"])

    var user by mutableStateOf<User?>(null)
        private set
    var account by mutableStateOf<Account?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    init {
        loadProfile()
    }

    fun loadProfile() {
        isLoading = true
        error = null

        getUserCase.getUser(
            userId,
            onSuccess = { u ->
                user = u
                getAccountByUserIdCase.getAccountByUserId(
                    userId,
                    onSuccess = { a ->
                        account = a
                        isLoading = false
                    },
                    onFailure = { error = it.message; isLoading = false }
                )
            },
            onFailure = { error = it.message; isLoading = false }
        )
    }
}
