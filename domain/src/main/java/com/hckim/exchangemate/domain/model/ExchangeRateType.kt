package com.hckim.exchangemate.domain.model

import com.hckim.exchangemate.domain.model.ExchangeRateType.entries

enum class ExchangeRateType(val code: String) {
    EXCHANGE_RATE("AP01"),      // 환율
    LOAN_RATE("AP02"),          // 대출금리
    INTERNATIONAL_RATE("AP03"); // 국제금리

    companion object {
        fun fromCode(code: String): ExchangeRateType? {
            return entries.find { it.code == code }
        }
    }
}
