package com.example.lucas.presentation.transfer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.model.User
import com.example.lucas.domain.usecase.CreateTransferCase
import com.example.lucas.domain.usecase.GetAccountByUserIdCase
import com.example.lucas.domain.usecase.GetUserCase

class TransferViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    val getUserCase by lazy { GetUserCase() }
    val getAccountByUserIdCase by lazy { GetAccountByUserIdCase() }
    val createTransferCase by lazy { CreateTransferCase() }

    val userId: String = checkNotNull(savedStateHandle["userId"])
    var user by mutableStateOf<User?>(null)
    var account by mutableStateOf<Account?>(null)
    var transfer by mutableStateOf<Transfer?>(null)


    var destinationAccount by mutableStateOf("")
    var amount by mutableStateOf("")
    var description by mutableStateOf("")

    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)


    init {
        loadData()
    }

    fun loadData() {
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

    fun sendTransfer() {
        if (isLoading) return

        val sourceAccount = account
        if (sourceAccount == null) {
            error = "No se pudo cargar tu cuenta"
            return
        }

        isLoading = true
        error = null

        createTransferCase.createTransfer(
            sourceAccount = sourceAccount,
            sourceName = "${user?.name} ${user?.lastname}",
            destinationAccountNumber = destinationAccount,
            amount = amount.toLongOrNull() ?: 0,
            description = description,
            onSuccess = { t ->
                transfer = t
                isLoading = false
            },
            onFailure = { error = it.message; isLoading = false }
        )
    }
}
