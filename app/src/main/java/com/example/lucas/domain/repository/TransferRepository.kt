package com.example.lucas.domain.repository

import com.example.lucas.domain.model.Transfer


interface TransferRepository {

    fun getLastTransfersAccount(accountId: String, onSuccess: (List<Transfer>?) -> Unit, onFailure: (Exception) -> Unit)
    fun getAllTransferAccount(accountId: String, onSuccess: (List<Transfer>?) -> Unit, onFailure: (Exception) -> Unit)
    fun createTransfer(transfer: Transfer, onSuccess: (Transfer) -> Unit, onFailure: (Exception) -> Unit)

}