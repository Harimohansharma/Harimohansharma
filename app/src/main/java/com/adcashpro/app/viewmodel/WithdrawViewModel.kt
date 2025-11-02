package com.adcashpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adcashpro.app.data.model.PaymentMethod
import com.adcashpro.app.data.model.Transaction
import com.adcashpro.app.data.model.TransactionStatus
import com.adcashpro.app.data.model.TransactionType
import com.adcashpro.app.data.model.User
import com.adcashpro.app.data.model.WithdrawalRequest
import com.adcashpro.app.data.repository.TransactionRepository
import com.adcashpro.app.data.repository.UserRepository
import com.adcashpro.app.data.repository.WithdrawalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WithdrawViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val withdrawalRepository: WithdrawalRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _withdrawalState = MutableStateFlow<WithdrawalState>(WithdrawalState.Idle)
    val withdrawalState: StateFlow<WithdrawalState> = _withdrawalState.asStateFlow()

    private val _selectedPaymentMethod = MutableStateFlow(PaymentMethod.PAYPAL)
    val selectedPaymentMethod: StateFlow<PaymentMethod> = _selectedPaymentMethod.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            userRepository.getCurrentUserId()?.let { userId ->
                userRepository.observeUser(userId).collect { user ->
                    _user.value = user
                }
            }
        }
    }

    fun selectPaymentMethod(method: PaymentMethod) {
        _selectedPaymentMethod.value = method
    }

    fun requestWithdrawal(amount: Double, paymentDetails: String) {
        viewModelScope.launch {
            _withdrawalState.value = WithdrawalState.Loading
            
            val user = _user.value
            if (user == null) {
                _withdrawalState.value = WithdrawalState.Error("User not found")
                return@launch
            }

            if (amount < WithdrawalRepository.MINIMUM_WITHDRAWAL) {
                _withdrawalState.value = WithdrawalState.Error(
                    "Minimum withdrawal amount is $${WithdrawalRepository.MINIMUM_WITHDRAWAL}"
                )
                return@launch
            }

            if (amount > user.balance) {
                _withdrawalState.value = WithdrawalState.Error("Insufficient balance")
                return@launch
            }

            val request = WithdrawalRequest(
                userId = user.uid,
                amount = amount,
                paymentMethod = _selectedPaymentMethod.value,
                paymentDetails = paymentDetails
            )

            withdrawalRepository.createWithdrawalRequest(request).fold(
                onSuccess = { requestId ->
                    // Deduct from balance
                    userRepository.updateBalance(user.uid, -amount)
                    
                    // Create transaction record
                    val transaction = Transaction(
                        userId = user.uid,
                        type = TransactionType.WITHDRAWAL,
                        amount = amount,
                        description = "Withdrawal request",
                        status = TransactionStatus.PENDING
                    )
                    transactionRepository.createTransaction(transaction)
                    
                    _withdrawalState.value = WithdrawalState.Success
                },
                onFailure = { error ->
                    _withdrawalState.value = WithdrawalState.Error(
                        error.message ?: "Withdrawal request failed"
                    )
                }
            )
        }
    }

    fun resetState() {
        _withdrawalState.value = WithdrawalState.Idle
    }
}

sealed class WithdrawalState {
    object Idle : WithdrawalState()
    object Loading : WithdrawalState()
    object Success : WithdrawalState()
    data class Error(val message: String) : WithdrawalState()
}
