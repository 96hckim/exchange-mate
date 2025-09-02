package com.hckim.exchangemate.remote.model

import com.hckim.exchangemate.data.model.ExchangeRateEntity
import com.hckim.exchangemate.remote.RemoteMapper
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ExchangeRateResponse(
    @SerialName("RESULT") val result: Int,
    @SerialName("CUR_UNIT") val curUnit: String,
    @SerialName("CUR_NM") val curNm: String,
    @SerialName("TTB") val ttb: String,
    @SerialName("TTS") val tts: String,
    @SerialName("DEAL_BAS_R") val dealBasR: String,
    @SerialName("BKPR") val bkpr: String,
    @SerialName("YY_EFEE_R") val yyEfeeR: String,
    @SerialName("TEN_DD_EFEE_R") val tenDdEfeeR: String,
    @SerialName("KFTC_DEAL_BAS_R") val kftcDealBasR: String,
    @SerialName("KFTC_BKPR") val kftcBkpr: String
) : RemoteMapper<ExchangeRateEntity> {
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
        kftcBkpr = kftcBkpr
    )
}
