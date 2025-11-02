package com.adcashpro.app.data.model

data class Transaction(
    val id: String = "",
    val userId: String = "",
    val type: TransactionType = TransactionType.AD_REWARD,
    val amount: Double = 0.0,
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val status: TransactionStatus = TransactionStatus.COMPLETED
)

enum class TransactionType {
    AD_REWARD,
    REFERRAL_BONUS,
    DAILY_BONUS,
    WITHDRAWAL,
    ADJUSTMENT
}

enum class TransactionStatus {
    PENDING,
    COMPLETED,
    FAILED,
    CANCELLED
}
