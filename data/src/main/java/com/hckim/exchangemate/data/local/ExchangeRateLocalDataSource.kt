package com.hckim.exchangemate.data.local

import com.hckim.exchangemate.data.model.ExchangeRateEntity

interface ExchangeRateLocalDataSource {
    suspend fun getExchangeRates(): List<ExchangeRateEntity>?

    suspend fun saveExchangeRates(exchangeRates: List<ExchangeRateEntity>)
}
