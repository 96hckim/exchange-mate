package com.hckim.exchangemate.data.remote

import com.hckim.exchangemate.data.model.ExchangeRateEntity

interface ExchangeRateRemoteDataSource {
    suspend fun getExchangeRates(): List<ExchangeRateEntity>
}
