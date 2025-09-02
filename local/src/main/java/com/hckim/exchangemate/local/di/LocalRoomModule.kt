package com.hckim.exchangemate.local.di

import android.content.Context
import androidx.room.Room
import com.hckim.exchangemate.local.room.AppDatabase
import com.hckim.exchangemate.local.room.dao.ExchangeRateDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalRoomModule {
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
    ): AppDatabase = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "exchange-rate-database"
    )
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideExchangeRateDao(
        database: AppDatabase,
    ): ExchangeRateDao = database.exchangeRateDao()
}
