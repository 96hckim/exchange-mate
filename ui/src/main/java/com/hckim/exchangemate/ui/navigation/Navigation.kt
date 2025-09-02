package com.hckim.exchangemate.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hckim.exchangemate.ui.screen.ExchangeRateListScreen

@Composable
fun ExchangeRateApp() {
    val navController = rememberNavController()

    Scaffold(
        topBar = { TopBar(title = "환율 정보") }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.ExchangeRateList.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.ExchangeRateList.route) {
                ExchangeRateListScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(title: String) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold) },
    )
}
