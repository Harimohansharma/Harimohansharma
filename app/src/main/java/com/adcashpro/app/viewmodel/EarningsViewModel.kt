package com.adcashpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adcashpro.app.data.model.Transaction
import com.adcashpro.app.data.repository.TransactionRepository
import com.adcashpro.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EarningsViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            _isLoading.value = true
            userRepository.getCurrentUserId()?.let { userId ->
                transactionRepository.getUserTransactions(userId).fold(
                    onSuccess = { transactions ->
                        _transactions.value = transactions
                    },
                    onFailure = {
                        _transactions.value = emptyList()
                    }
                )
            }
            _isLoading.value = false
        }
    }

    fun refreshTransactions() {
        loadTransactions()
    }
}
