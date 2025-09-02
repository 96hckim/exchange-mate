package com.hckim.exchangemate.domain.repository

import com.hckim.exchangemate.dataresource.DataResource
import com.hckim.exchangemate.domain.model.ExchangeRate
import kotlinx.coroutines.flow.Flow

interface ExchangeRateRepository {
    fun getExchangeRates(): Flow<DataResource<List<ExchangeRate>>>
}
