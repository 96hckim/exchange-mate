package com.hckim.exchangemate.local.impl

import com.hckim.exchangemate.data.local.ExchangeRateLocalDataSource
import com.hckim.exchangemate.data.model.ExchangeRateEntity
import com.hckim.exchangemate.local.model.toLocal
import com.hckim.exchangemate.local.room.dao.ExchangeRateDao
import javax.inject.Inject

class ExchangeRateLocalDataSourceImpl @Inject constructor(
    private val exchangeRateDao: ExchangeRateDao,
) : ExchangeRateLocalDataSource {
    override suspend fun getExchangeRates(): List<ExchangeRateEntity>? =
        exchangeRateDao.getAll()?.map { it.toData() }

    override suspend fun saveExchangeRates(exchangeRates: List<ExchangeRateEntity>) {
        exchangeRateDao.insertAll(exchangeRates.map { it.toLocal() })
    }
}
