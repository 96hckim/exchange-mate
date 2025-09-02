package com.hckim.exchangemate.presentation.model

import com.hckim.exchangemate.domain.model.ExchangeRate
import com.hckim.exchangemate.domain.model.ExchangeRateResult

data class ExchangeRateModel(
    val result: ExchangeRateResult,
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
)

fun ExchangeRate.toPresentation(): ExchangeRateModel = ExchangeRateModel(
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
