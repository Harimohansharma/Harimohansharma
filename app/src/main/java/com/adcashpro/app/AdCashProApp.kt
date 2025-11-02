package com.adcashpro.app

import android.app.Application
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AdCashProApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize AdMob
        MobileAds.initialize(this) {}
    }
}
