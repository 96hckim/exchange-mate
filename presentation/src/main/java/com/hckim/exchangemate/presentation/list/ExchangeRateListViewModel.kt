package com.hckim.exchangemate.presentation.list

import com.hckim.exchangemate.dataresource.mapListDataResource
import com.hckim.exchangemate.domain.usecase.GetExchangeRatesUseCase
import com.hckim.exchangemate.presentation.base.BaseViewModel
import com.hckim.exchangemate.presentation.base.ViewEvent
import com.hckim.exchangemate.presentation.list.ExchangeRateListViewModel.Event
import com.hckim.exchangemate.presentation.model.ExchangeRateModel
import com.hckim.exchangemate.presentation.model.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ExchangeRateListViewModel @Inject constructor(
    private val getExchangeRatesUseCase: GetExchangeRatesUseCase,
) : BaseViewModel<Event>() {
    private val _exchangeRates = MutableStateFlow<List<ExchangeRateModel>>(emptyList())
    val exchangeRates = _exchangeRates.asStateFlow()

    init {
        loadExchangeRates()
    }

    fun loadExchangeRates() = launch {
        getExchangeRatesUseCase()
            .mapListDataResource { it.toPresentation() }
            .collectDataResource({
                _exchangeRates.value = it
            })
    }

    sealed class Event : ViewEvent
}