package com.hckim.exchangemate.domain.model

import com.hckim.exchangemate.domain.model.ExchangeRateResult.entries

enum class ExchangeRateResult(val code: Int) {
    SUCCESS(1),         // 성공
    DATA_ERROR(2),      // DATA코드 오류
    AUTH_ERROR(3),      // 인증코드 오류
    LIMIT_EXCEEDED(4);  // 일일제한횟수 마감

    companion object {
        fun fromCode(code: Int): ExchangeRateResult {
            return entries.find { it.code == code } ?: DATA_ERROR
        }
    }
}
