package com.adcashpro.app.utils

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

class AdManager(private val context: Context) {
    
    private var rewardedAd: RewardedAd? = null
    private var isLoading = false
    
    companion object {
        // Test Ad Unit ID for rewarded ads
        private const val AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917"
    }
    
    fun loadRewardedAd(
        onAdLoaded: () -> Unit,
        onAdFailedToLoad: (String) -> Unit
    ) {
        if (isLoading || rewardedAd != null) {
            return
        }
        
        isLoading = true
        val adRequest = AdRequest.Builder().build()
        
        RewardedAd.load(
            context,
            AD_UNIT_ID,
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                    isLoading = false
                    onAdLoaded()
                }
                
                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewardedAd = null
                    isLoading = false
                    onAdFailedToLoad(error.message)
                }
            }
        )
    }
    
    fun showRewardedAd(
        activity: Activity,
        onAdDismissed: () -> Unit,
        onUserEarnedReward: () -> Unit,
        onAdFailedToShow: (String) -> Unit
    ) {
        rewardedAd?.let { ad ->
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    rewardedAd = null
                    onAdDismissed()
                }
                
                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    rewardedAd = null
                    onAdFailedToShow(error.message)
                }
            }
            
            ad.show(activity) { rewardItem ->
                // User earned reward
                onUserEarnedReward()
            }
        } ?: run {
            onAdFailedToShow("Ad not loaded yet")
        }
    }
    
    fun isAdReady(): Boolean = rewardedAd != null
}
