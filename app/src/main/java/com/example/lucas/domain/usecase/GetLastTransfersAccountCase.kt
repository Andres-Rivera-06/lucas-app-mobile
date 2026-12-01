package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseTransferRepositoryImpl
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.repository.TransferRepository
import com.example.lucas.domain.model.Transfer

class GetLastTransfersAccountCase (
    val repository: TransferRepository = FirebaseTransferRepositoryImpl()
) {

    fun getTransfersAccount(
        accountId: String,
        onSuccess: (List<Transfer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (accountId.isBlank()) {
            onFailure(Exception("id de la cuenta obligatorio"))
            return
        }
        repository.getLastTransfersAccount(
            accountId.trim(),
            onSuccess = { transfers ->
                if (transfers != null) {
                    onSuccess(transfers)
                } else {
                    onFailure(Exception("La cuenta no tiene transferencias"))
                }
            },
            onFailure = onFailure
        )
    }
}