package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseTransferRepositoryImpl
import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.repository.TransferRepository

class GetAllTransfersAccountCase(
    val repository: TransferRepository = FirebaseTransferRepositoryImpl()
) {

    fun getAllTransfersAccount(
        accountId: String,
        onSuccess: (List<Transfer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (accountId.isBlank()) {
            onFailure(Exception("id de la cuenta obligatorio"))
            return
        }
        repository.getAllTransferAccount(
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