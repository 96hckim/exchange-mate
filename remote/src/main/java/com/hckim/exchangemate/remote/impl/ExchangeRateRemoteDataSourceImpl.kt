package com.hckim.exchangemate.remote.impl

import com.hckim.exchangemate.data.model.ExchangeRateEntity
import com.hckim.exchangemate.data.remote.ExchangeRateRemoteDataSource
import com.hckim.exchangemate.remote.api.ExchangeRateApi
import javax.inject.Inject

class ExchangeRateRemoteDataSourceImpl @Inject constructor(
    private val exchangeRateApi: ExchangeRateApi,
) : ExchangeRateRemoteDataSource {
    override suspend fun getExchangeRates(): List<ExchangeRateEntity> =
        exchangeRateApi.getExchangeRates().map { it.toData() }
}
