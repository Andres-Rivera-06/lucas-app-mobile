package com.example.lucas.data.dataSource

import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.repository.TransferRepository
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.Filter
import com.google.firebase.firestore.Query
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestoreException

class FirebaseTransferRepositoryImpl(
    val firestore: FirebaseFirestore = Firebase.firestore
) : TransferRepository {

    val transfersCollection = firestore.collection("TRANSFERS")
    val accountsCollection = firestore.collection("ACCOUNTS")

    override fun getLastTransfersAccount(
        accountId: String,
        onSuccess: (List<Transfer>?) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        transfersCollection
            .where(
                Filter.or(
                    Filter.equalTo("sourceAccountId", accountId),
                    Filter.equalTo("destinationAccountId", accountId)
                )
            )
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(5)
            .get()
            .addOnSuccessListener { result ->
                val transfers = result.documents.mapNotNull { doc ->
                    doc.toObject(Transfer::class.java)?.copy(id = doc.id)
                }
                onSuccess(transfers)
            }
            .addOnFailureListener { onFailure(it) }
    }

    override fun getAllTransferAccount(
        accountId: String,
        onSuccess: (List<Transfer>?) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        transfersCollection
            .where(
                Filter.or(
                    Filter.equalTo("sourceAccountId", accountId),
                    Filter.equalTo("destinationAccountId", accountId)
                )
            )
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                val transfers = result.documents.mapNotNull { doc ->
                    doc.toObject(Transfer::class.java)?.copy(id = doc.id)
                }
                onSuccess(transfers)
            }
            .addOnFailureListener { onFailure(it) }
    }

    override fun createTransfer(
        transfer: Transfer,
        onSuccess: (Transfer) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val sourceRef = accountsCollection.document(transfer.sourceAccountId)
        val destinationRef = accountsCollection.document(transfer.destinationAccountId)
        val transferRef = transfersCollection.document()

        firestore.runTransaction { transaction ->
            val sourceSnapshot = transaction.get(sourceRef)
            val destinationSnapshot = transaction.get(destinationRef)

            if (!destinationSnapshot.exists()) {
                throw FirebaseFirestoreException(
                    "La cuenta destino no existe",
                    FirebaseFirestoreException.Code.ABORTED
                )
            }

            val sourceBalance = sourceSnapshot.getLong("balance") ?: 0
            val destinationBalance = destinationSnapshot.getLong("balance") ?: 0

            if (sourceBalance < transfer.amount) {
                throw FirebaseFirestoreException(
                    "Saldo insuficiente",
                    FirebaseFirestoreException.Code.ABORTED
                )
            }

            val newTransfer = transfer.copy(id = transferRef.id, createdAt = Timestamp.now())

            transaction.update(sourceRef, "balance", sourceBalance - transfer.amount)
            transaction.update(destinationRef, "balance", destinationBalance + transfer.amount)
            transaction.set(transferRef, newTransfer)

            newTransfer
        }
            .addOnSuccessListener { savedTransfer -> onSuccess(savedTransfer) }
            .addOnFailureListener { onFailure(it) }
    }

}
