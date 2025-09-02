package com.hckim.exchangemate.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hckim.exchangemate.local.model.ExchangeRateLocal
import com.hckim.exchangemate.local.room.dao.ExchangeRateDao

@Database(
    entities = [
        ExchangeRateLocal::class,
    ],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun exchangeRateDao(): ExchangeRateDao
}
