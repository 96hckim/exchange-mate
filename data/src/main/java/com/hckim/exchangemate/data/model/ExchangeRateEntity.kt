package com.hckim.exchangemate.data.model

import com.hckim.exchangemate.data.DataMapper
import com.hckim.exchangemate.domain.model.ExchangeRate
import com.hckim.exchangemate.domain.model.ExchangeRateResult

data class ExchangeRateEntity(
    val result: Int,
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
) : DataMapper<ExchangeRate> {
    override fun toDomain() = ExchangeRate(
        result = ExchangeRateResult.fromCode(result),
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
