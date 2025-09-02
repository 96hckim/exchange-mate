package com.hckim.exchangemate.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.hckim.exchangemate.data.model.ExchangeRateEntity
import com.hckim.exchangemate.local.LocalMapper

@Entity(
    tableName = "exchangeRates",
)
data class ExchangeRateLocal(
    val result: Int,
    @PrimaryKey
    val curUnit: String,
    val curNm: String,
    val ttb: String,
    val tts: String,
    val dealBasR: String,
    val bkpr: String,
    val yyEfeeR: String,
    val tenDdEfeeR: String,
    val kftcDealBasR: String,
    val kftcBkpr: String,
) : LocalMapper<ExchangeRateEntity> {
    override fun toData() = ExchangeRateEntity(
        result = result,
        curUnit = curUnit,
        curNm = curNm,
        ttb = ttb,
        tts = tts,
        dealBasR = dealBasR,
        bkpr = bkpr,
        yyEfeeR = yyEfeeR,
        tenDdEfeeR = tenDdEfeeR,
        kftcDealBasR = kftcDealBasR,
        kftcBkpr = kftcBkpr,
    )
}

fun ExchangeRateEntity.toLocal() = ExchangeRateLocal(
    result = result,
    curUnit = curUnit,
    curNm = curNm,
    ttb = ttb,
    tts = tts,
    dealBasR = dealBasR,
    bkpr = bkpr,
    yyEfeeR = yyEfeeR,
    tenDdEfeeR = tenDdEfeeR,
    kftcDealBasR = kftcDealBasR,
    kftcBkpr = kftcBkpr,
)
