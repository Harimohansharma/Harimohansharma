package com.adcashpro.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adcashpro.app.data.model.AdReward
import com.adcashpro.app.data.model.Transaction
import com.adcashpro.app.data.model.TransactionStatus
import com.adcashpro.app.data.model.TransactionType
import com.adcashpro.app.data.model.User
import com.adcashpro.app.data.repository.TransactionRepository
import com.adcashpro.app.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _adLoadingState = MutableStateFlow<AdLoadingState>(AdLoadingState.Idle)
    val adLoadingState: StateFlow<AdLoadingState> = _adLoadingState.asStateFlow()

    private val _availableAds = MutableStateFlow(AdReward.MAX_ADS_PER_DAY)
    val availableAds: StateFlow<Int> = _availableAds.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            userRepository.getCurrentUserId()?.let { userId ->
                userRepository.observeUser(userId).collect { user ->
                    _user.value = user
                    user?.let {
                        updateDailyStreak(it)
                        calculateAvailableAds(it)
                    }
                }
            }
        }
    }

    private fun updateDailyStreak(user: User) {
        viewModelScope.launch {
            val currentTime = System.currentTimeMillis()
            val lastAdTime = user.lastAdWatchDate
            val daysDifference = TimeUnit.MILLISECONDS.toDays(currentTime - lastAdTime)

            when {
                daysDifference == 0L -> {
                    // Same day, no change
                }
                daysDifference == 1L -> {
                    // Next day, increment streak
                    userRepository.updateDailyStreak(user.uid, user.dailyStreak + 1)
                }
                else -> {
                    // Streak broken, reset to 0
                    userRepository.updateDailyStreak(user.uid, 0)
                }
            }
        }
    }

    private fun calculateAvailableAds(user: User) {
        viewModelScope.launch {
            val currentTime = System.currentTimeMillis()
            val lastAdTime = user.lastAdWatchDate
            val isSameDay = TimeUnit.MILLISECONDS.toDays(currentTime - lastAdTime) == 0L

            if (isSameDay) {
                val todayAds = user.adsWatched
                _availableAds.value = (AdReward.MAX_ADS_PER_DAY - todayAds).coerceAtLeast(0)
            } else {
                _availableAds.value = AdReward.MAX_ADS_PER_DAY
            }
        }
    }

    fun onAdWatchStarted() {
        _adLoadingState.value = AdLoadingState.Loading
    }

    fun onAdWatchCompleted() {
        viewModelScope.launch {
            _user.value?.let { user ->
                val reward = calculateReward(user)
                
                // Update user balance
                userRepository.updateBalance(user.uid, reward.totalAmount)
                userRepository.incrementAdsWatched(user.uid)
                
                // Create transaction record
                val transaction = Transaction(
                    userId = user.uid,
                    type = TransactionType.AD_REWARD,
                    amount = reward.totalAmount,
                    description = "Watched rewarded ad",
                    status = TransactionStatus.COMPLETED
                )
                transactionRepository.createTransaction(transaction)
                
                _adLoadingState.value = AdLoadingState.Success(reward.totalAmount)
                
                // Reset to idle after showing success
                kotlinx.coroutines.delay(2000)
                _adLoadingState.value = AdLoadingState.Idle
            }
        }
    }

    fun onAdWatchFailed(error: String) {
        _adLoadingState.value = AdLoadingState.Error(error)
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000)
            _adLoadingState.value = AdLoadingState.Idle
        }
    }

    private fun calculateReward(user: User): AdReward {
        val streakBonus = (user.dailyStreak * AdReward.STREAK_BONUS_PER_DAY)
            .coerceAtMost(AdReward.MAX_STREAK_BONUS)
        
        return AdReward(
            baseAmount = AdReward.BASE_REWARD,
            bonusMultiplier = 1.0,
            streakBonus = streakBonus
        )
    }
}

sealed class AdLoadingState {
    object Idle : AdLoadingState()
    object Loading : AdLoadingState()
    data class Success(val amount: Double) : AdLoadingState()
    data class Error(val message: String) : AdLoadingState()
}
