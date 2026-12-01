package com.example.lucas.presentation.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.User
import kotlin.getValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.usecase.GetUserCase
import com.example.lucas.domain.usecase.GetAccountByUserIdCase
import com.example.lucas.domain.usecase.GetLastTransfersAccountCase

class HomeViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    val getUserCase by lazy { GetUserCase() }
    val getAccountByUserIdCase by lazy { GetAccountByUserIdCase() }
    val getLastTransfersAccountCase by lazy { GetLastTransfersAccountCase() }

    val userId: String = checkNotNull(savedStateHandle["userId"])

    var user by mutableStateOf<User?>(null)
    var account by mutableStateOf<Account?>(null)
    var lastTransfers by mutableStateOf<List<Transfer>>(emptyList())

    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    init {
        getHomeData()
    }

    fun getHomeData() {
        isLoading = true

        getUserCase.getUser(
            userId,
            onSuccess = {
                user = it;
                getAccountByUserIdCase.getAccountByUserId(
                    userId,
                    onSuccess = {
                        account = it;
                        getLastTransfersAccountCase.getTransfersAccount(
                            account!!.id,
                            onSuccess = {
                                lastTransfers = it;
                                isLoading = false
                            },
                            onFailure = { error = it.message; isLoading = false; }
                        )
                    },
                    onFailure = { error = it.message; isLoading = false }
                )
            },
            onFailure = { error = it.message; isLoading = false; }
        )
    }
}