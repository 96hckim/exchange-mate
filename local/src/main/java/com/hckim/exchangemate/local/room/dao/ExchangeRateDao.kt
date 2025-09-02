package com.hckim.exchangemate.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hckim.exchangemate.local.model.ExchangeRateLocal

@Dao
interface ExchangeRateDao {
    @Query("SELECT * FROM exchangeRates")
    suspend fun getAll(): List<ExchangeRateLocal>?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(rates: List<ExchangeRateLocal>)
}