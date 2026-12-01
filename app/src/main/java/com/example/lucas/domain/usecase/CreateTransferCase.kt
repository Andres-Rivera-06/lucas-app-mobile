package com.example.lucas.domain.usecase

import com.example.lucas.data.dataSource.FirebaseAccountRepositoryImpl
import com.example.lucas.data.dataSource.FirebaseTransferRepositoryImpl
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.repository.AccountRepository
import com.example.lucas.domain.repository.TransferRepository

class CreateTransferCase(
    val transferRepository: TransferRepository = FirebaseTransferRepositoryImpl(),
    val accountRepository: AccountRepository = FirebaseAccountRepositoryImpl(),
    val getUserCase: GetUserCase = GetUserCase()
) {

    fun createTransfer(
        sourceAccount: Account,
        sourceName: String,
        destinationAccountNumber: String,
        amount: Long,
        description: String,
        onSuccess: (Transfer) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        if (destinationAccountNumber.isBlank()) {
            onFailure(Exception("Cuenta destino obligatoria"))
            return
        }
        if (amount <= 0) {
            onFailure(Exception("El monto debe ser mayor a 0"))
            return
        }
        if (amount > sourceAccount.balance) {
            onFailure(Exception("Saldo insuficiente"))
            return
        }
        if (destinationAccountNumber.trim() == sourceAccount.accountNumber) {
            onFailure(Exception("No puedes transferir a tu misma cuenta"))
            return
        }

        accountRepository.getAccountByNumber(
            destinationAccountNumber.trim(),
            onSuccess = { destinationAccount ->
                if (destinationAccount == null) {
                    onFailure(Exception("La cuenta destino no existe"))
                } else {
                    getUserCase.getUser(
                        destinationAccount.userId,
                        onSuccess = { destinationUser ->
                            val transfer = Transfer(
                                sourceAccountId = sourceAccount.id,
                                destinationAccountId = destinationAccount.id,
                                sourceName = sourceName,
                                destinationName = "${destinationUser.name} ${destinationUser.lastname}",
                                amount = amount,
                                description = description.trim()
                            )

                            transferRepository.createTransfer(
                                transfer,
                                onSuccess = onSuccess,
                                onFailure = onFailure
                            )
                        },
                        onFailure = onFailure
                    )
                }
            },
            onFailure = onFailure
        )
    }
}