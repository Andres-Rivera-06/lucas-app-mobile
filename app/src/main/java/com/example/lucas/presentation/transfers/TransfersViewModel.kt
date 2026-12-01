package com.example.lucas.presentation.transfers

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lucas.domain.model.Transfer
import kotlin.getValue
import com.example.lucas.domain.usecase.GetAllTransfersAccountCase

class TransfersViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {

    val getAllTransfersAccountCase by lazy { GetAllTransfersAccountCase() }

    val accountId: String = checkNotNull(savedStateHandle["accountId"])

    var transfers by mutableStateOf<List<Transfer>>(emptyList())

    var isLoading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)

    init {
        loadTransfers()
    }

    fun loadTransfers() {
        isLoading = true
        getAllTransfersAccountCase.getAllTransfersAccount(
            accountId,
            onSuccess = { transfers = it; isLoading = false },
            onFailure = { error = it.message; isLoading = false; }
        )
    }
}