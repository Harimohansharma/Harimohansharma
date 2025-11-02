package com.adcashpro.app.data.model

data class WithdrawalRequest(
    val id: String = "",
    val userId: String = "",
    val amount: Double = 0.0,
    val paymentMethod: PaymentMethod = PaymentMethod.PAYPAL,
    val paymentDetails: String = "",
    val status: WithdrawalStatus = WithdrawalStatus.PENDING,
    val requestedAt: Long = System.currentTimeMillis(),
    val processedAt: Long = 0L,
    val notes: String = ""
)

enum class PaymentMethod {
    PAYPAL,
    BANK_TRANSFER,
    CRYPTO,
    GIFT_CARD
}

enum class WithdrawalStatus {
    PENDING,
    PROCESSING,
    COMPLETED,
    REJECTED
}
