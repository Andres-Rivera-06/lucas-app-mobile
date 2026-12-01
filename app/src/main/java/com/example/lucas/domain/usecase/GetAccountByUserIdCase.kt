package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseAccountRepositoryImpl
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.repository.AccountRepository

class GetAccountByUserIdCase (
    val repository: AccountRepository = FirebaseAccountRepositoryImpl()
) {
    fun getAccountByUserId(
        userId: String,
        onSuccess: (Account) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (userId.isBlank()) {
            onFailure(Exception("id del usuario obligatorio"))
            return
        }
        repository.getAccountByUserId(
            userId.trim(),
            onSuccess = { account ->
                if (account != null) {
                    onSuccess(account)
                } else {
                    onFailure(Exception("Cuenta no encontrado"))
                }
            },
            onFailure = onFailure
        )
    }
}