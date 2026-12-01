package com.example.lucas.domain.model

import com.google.firebase.Timestamp

data class Transfer (
    val id: String = "",
    val sourceAccountId: String = "",
    val destinationAccountId: String = "",
    val destinationName: String = "",
    val sourceName: String = "",
    val amount: Long = 0,
    val description: String = "",
    val createdAt: Timestamp? = null
)