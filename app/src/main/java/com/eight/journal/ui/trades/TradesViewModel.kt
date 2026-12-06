package com.eight.journal.ui.trades

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.usecase.GetTradesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class TradesViewModel @Inject constructor(
    private val getTradesUseCase: GetTradesUseCase
) : ViewModel() {

    // Filter state
    private val _filter = MutableStateFlow(TradeFilter())
    val filter: kotlinx.coroutines.flow.StateFlow<TradeFilter> = _filter

    // Filtered trades
    val filteredTrades = combine(getTradesUseCase(), filter) { trades, filter ->
        trades.filter { trade ->
            (filter.symbol.isNullOrBlank() || trade.symbol.contains(filter.symbol, ignoreCase = true)) &&
            (filter.startDate == null || trade.entryDateTime >= filter.startDate!!.atStartOfDay()) &&
            (filter.endDate == null || trade.entryDateTime <= filter.endDate!!.atTime(23, 59, 59)) &&
            (filter.result == null || trade.result == filter.result) &&
            (filter.session.isNullOrBlank() || trade.session == filter.session) &&
            (filter.setupType.isNullOrBlank() || trade.setupType == filter.setupType)
        }.sortedByDescending { it.entryDateTime }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun updateSymbol(symbol: String?) {
        _filter.value = _filter.value.copy(symbol = symbol)
    }

    fun updateDateRange(start: LocalDateTime?, end: LocalDateTime?) {
        _filter.value = _filter.value.copy(startDate = start?.toLocalDate(), endDate = end?.toLocalDate())
    }

    fun updateResult(result: com.eight.journal.domain.model.TradeResult?) {
        _filter.value = _filter.value.copy(result = result)
    }

    fun updateSession(session: String?) {
        _filter.value = _filter.value.copy(session = session)
    }

    fun updateSetupType(setupType: String?) {
        _filter.value = _filter.value.copy(setupType = setupType)
    }

    fun clearFilters() {
        _filter.value = TradeFilter()
    }
}

data class TradeFilter(
    val symbol: String? = null,
    val startDate: kotlinx.datetime.LocalDate? = null,
    val endDate: kotlinx.datetime.LocalDate? = null,
    val result: com.eight.journal.domain.model.TradeResult? = null,
    val session: String? = null,
    val setupType: String? = null
)