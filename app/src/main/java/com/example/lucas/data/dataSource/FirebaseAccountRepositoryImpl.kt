package com.example.lucas.data.dataSource

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.example.lucas.domain.model.Account
import com.example.lucas.domain.repository.AccountRepository

class FirebaseAccountRepositoryImpl(
    val firestore: FirebaseFirestore = Firebase.firestore
) : AccountRepository {

    val accountsCollection = firestore.collection("ACCOUNTS")

    override fun getAccountByUserId(
        userId: String,
        onSuccess: (Account?) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        accountsCollection
            .whereEqualTo("userId", userId)
            .limit(1)
            .get()
            .addOnSuccessListener { result ->
                val doc = result.documents.firstOrNull()
                val account = doc?.toObject(Account::class.java)?.copy(id = doc.id)
                onSuccess(account)
            }
            .addOnFailureListener { onFailure(it) }
    }

    override fun getAccountByNumber(
        accountNumber: String,
        onSuccess: (Account?) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        accountsCollection
            .whereEqualTo("accountNumber", accountNumber)
            .limit(1)
            .get()
            .addOnSuccessListener { result ->
                val doc = result.documents.firstOrNull()
                val account = doc?.toObject(Account::class.java)?.copy(id = doc.id)
                onSuccess(account)
            }
            .addOnFailureListener { onFailure(it) }
    }

}