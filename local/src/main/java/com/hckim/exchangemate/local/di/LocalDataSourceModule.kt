package com.hckim.exchangemate.local.di

import com.hckim.exchangemate.data.local.ExchangeRateLocalDataSource
import com.hckim.exchangemate.local.impl.ExchangeRateLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalDataSourceModule {
    @Binds
    @Singleton
    abstract fun bindExchangeRateLocalDataSource(
        source: ExchangeRateLocalDataSourceImpl,
    ): ExchangeRateLocalDataSource
}
