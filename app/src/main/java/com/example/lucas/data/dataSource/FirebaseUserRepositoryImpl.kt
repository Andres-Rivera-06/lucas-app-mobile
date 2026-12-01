package com.example.lucas.data.dataSource

import com.example.lucas.domain.model.Account
import com.example.lucas.domain.model.User
import com.example.lucas.domain.repository.UserRepository
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.firestore

class FirebaseUserRepositoryImpl(
    val firestore: FirebaseFirestore = Firebase.firestore
) : UserRepository {

    val usersCollection = firestore.collection("USERS")
    val accountsCollection = firestore.collection("ACCOUNTS")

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

    override fun loginUser(
        id: String,
        password: String,
        onSuccess: (User) -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        usersCollection.document(id.trim()).get()
            .addOnSuccessListener { snapshot ->
                val user = snapshot.toObject(User::class.java)?.copy(id = snapshot.id)

                if (user?.password == password) {
                    onSuccess(user)
                } else {
                    onFailure(Exception("Usuario o contraseña incorrectos"))
                }
            }
            .addOnFailureListener { onFailure(it) }
    }

    override fun registerUser(
        user: User,
        onSuccess: (User) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val userRef = usersCollection.document(user.id)
        val accountRef = accountsCollection.document()

        firestore.runTransaction { transaction ->
            val userSnapshot = transaction.get(userRef)

            if (userSnapshot.exists()) {
                throw FirebaseFirestoreException(
                    "Ya existe un usuario con ese documento",
                    FirebaseFirestoreException.Code.ABORTED
                )
            }

            val account = Account(
                accountNumber = user.id + user.name,
                balance = 0,
                userId = user.id
            )

            transaction.set(userRef, user)
            transaction.set(accountRef, account)

            user
        }
            .addOnSuccessListener { newUser -> onSuccess(newUser) }
            .addOnFailureListener { onFailure(it) }
    }
}