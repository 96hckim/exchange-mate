package com.hckim.exchangemate.domain.usecase

import com.hckim.exchangemate.domain.repository.ExchangeRateRepository
import javax.inject.Inject

class GetExchangeRatesUseCase @Inject constructor(
    private val exchangeRateRepository: ExchangeRateRepository,
) {
    operator fun invoke() = exchangeRateRepository.getExchangeRates()
}
