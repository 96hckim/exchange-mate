package com.hckim.exchangemate.domain.model

data class ExchangeRate(
    val result: ExchangeRateResult, // 조회 결과
    val curUnit: String,            // 통화 코드 (예: USD)
    val curNm: String,              // 국가/통화명 (예: 미국 달러)
    val ttb: String,                // 전신환 받으실 때 환율
    val tts: String,                // 전신환 보내실 때 환율
    val dealBasR: String,           // 매매 기준율
    val bkpr: String,               // 장부가격
    val yyEfeeR: String,            // 년환가료율
    val tenDdEfeeR: String,         // 10일환가료율
    val kftcDealBasR: String,       // 서울외국환중개 매매기준율
    val kftcBkpr: String,           // 서울외국환중개 장부가격
)
