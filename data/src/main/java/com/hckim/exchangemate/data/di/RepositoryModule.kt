package com.hckim.exchangemate.data.di

import com.hckim.exchangemate.data.impl.ExchangeRateRepositoryImpl
import com.hckim.exchangemate.domain.repository.ExchangeRateRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindExchangeRateRepository(
        repo: ExchangeRateRepositoryImpl,
    ): ExchangeRateRepository
}
