package com.example.lucas.domain.repository

import com.example.lucas.domain.model.Account


interface AccountRepository {

    fun getAccountByUserId(userId: String, onSuccess: (Account?) -> Unit, onFailure: (Exception) -> Unit)
    fun getAccountByNumber(accountNumber: String, onSuccess: (Account?) -> Unit, onFailure: (Exception) -> Unit)

}