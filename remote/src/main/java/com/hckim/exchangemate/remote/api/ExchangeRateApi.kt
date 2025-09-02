package com.hckim.exchangemate.remote.api

import com.hckim.exchangemate.remote.model.ExchangeRateResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ExchangeRateApi {


    /**
     * @authkey 인증키(필수) : OpenAPI 신청시 발급된 인증키
     * @searchdate 검색요청날짜 : ex) 2015-01-01, 20150101, (DEFAULT)현재일
     * @data 검색요청API타입 : AP01 : 환율, AP02 : 대출금리, AP03 : 국제금리
     */
    @GET("")
    suspend fun getExchangeRates(
        @Query("authkey") authKey: String = BuildConfig.API_KEY,
//        @Query("searchdate") searchDate: String? = null,
        @Query("data") data: String = "AP01",
    ): List<ExchangeRateResponse>
}
