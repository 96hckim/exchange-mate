package com.hckim.exchangemate.ui.navigation

sealed class Screen(val route: String) {
    object ExchangeRateList : Screen("exchange_rate_list")
}
