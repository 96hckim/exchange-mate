package com.hckim.exchangemate.data.impl

import com.hckim.exchangemate.data.bound.flowDataResource
import com.hckim.exchangemate.data.local.ExchangeRateLocalDataSource
import com.hckim.exchangemate.data.remote.ExchangeRateRemoteDataSource
import com.hckim.exchangemate.dataresource.DataResource
import com.hckim.exchangemate.domain.model.ExchangeRate
import com.hckim.exchangemate.domain.repository.ExchangeRateRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExchangeRateRepositoryImpl @Inject constructor(
    private val exchangeRateRemoteDataSource: ExchangeRateRemoteDataSource,
    private val exchangeRateLocalDataSource: ExchangeRateLocalDataSource,
) : ExchangeRateRepository {
    override fun getExchangeRates(): Flow<DataResource<List<ExchangeRate>>> = flowDataResource(
        { exchangeRateRemoteDataSource.getExchangeRates() },
        { exchangeRateLocalDataSource.getExchangeRates() },
        { exchangeRateLocalDataSource.saveExchangeRates(it) }
    )
}
