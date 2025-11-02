package com.adcashpro.app.data.model

data class User(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val photoUrl: String = "",
    val balance: Double = 0.0,
    val totalEarnings: Double = 0.0,
    val adsWatched: Int = 0,
    val dailyStreak: Int = 0,
    val lastAdWatchDate: Long = 0L,
    val referralCode: String = "",
    val referredBy: String = "",
    val referralEarnings: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
