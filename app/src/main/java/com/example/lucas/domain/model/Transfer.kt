package com.example.lucas.domain.model

data class Transfer (
    val id: String,
    val sourceAccountId: String,
    val destinationAccountId: String,
    val counterPartName: String,
    val amount: String,
    val date: String
)