package com.example.lucas.data.dataSource

import com.example.lucas.domain.model.User
import com.example.lucas.domain.repository.UserRepository
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class FirebaseUserRespositoryImpl(
    private val firestore: FirebaseFirestore = Firebase.firestore
): UserRepository {

    private val usersCollection = firestore.collection("users")

    override fun getUser(
        id: String,
        onSuccess: (User?) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        usersCollection.document(id).get()
            .addOnSuccessListener { snapshot ->
                val user = snapshot.toObject(User::class.java)?.copy(id = snapshot.id)
                onSuccess(user)
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }


    override fun addUser(user: User, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        usersCollection.document(user.id)
            .set(user)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
}