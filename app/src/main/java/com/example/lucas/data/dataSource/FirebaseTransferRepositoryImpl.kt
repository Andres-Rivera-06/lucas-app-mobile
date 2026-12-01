package com.example.lucas.data.dataSource

import com.example.lucas.domain.model.Transfer
import com.example.lucas.domain.repository.TransferRepository
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.Filter
import com.google.firebase.firestore.Query

class FirebaseTransferRepositoryImpl(
    private val firestore: FirebaseFirestore = Firebase.firestore
) : TransferRepository {

    private val transfersCollection = firestore.collection("TRANSFERS")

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
}
