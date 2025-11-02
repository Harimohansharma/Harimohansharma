package com.adcashpro.app.data.model

data class AdReward(
    val baseAmount: Double = 0.05,
    val bonusMultiplier: Double = 1.0,
    val streakBonus: Double = 0.0,
    val totalAmount: Double = baseAmount * bonusMultiplier + streakBonus
) {
    companion object {
        const val BASE_REWARD = 0.05 // $0.05 per ad
        const val STREAK_BONUS_PER_DAY = 0.01 // $0.01 extra per day of streak
        const val MAX_STREAK_BONUS = 0.10 // Max $0.10 bonus
        const val MAX_ADS_PER_DAY = 50
    }
}
