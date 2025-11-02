package com.adcashpro.app.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Auth : Screen("auth")
    object Home : Screen("home")
    object Earnings : Screen("earnings")
    object Profile : Screen("profile")
    object Withdraw : Screen("withdraw")
}
