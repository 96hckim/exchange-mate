package com.hckim.exchangemate.remote.di

import com.hckim.exchangemate.data.remote.ExchangeRateRemoteDataSource
import com.hckim.exchangemate.remote.impl.ExchangeRateRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RemoteDataSourceModule {
    @Binds
    @Singleton
    abstract fun bindExchangeRateRemoteDataSource(
        source: ExchangeRateRemoteDataSourceImpl,
    ): ExchangeRateRemoteDataSource
}
