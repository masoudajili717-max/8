package com.eight.journal.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.usecase.CalculateStatsUseCase
import com.eight.journal.domain.usecase.GetAccountsUseCase
import com.eight.journal.domain.usecase.GetTradesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTradesUseCase: GetTradesUseCase,
    private val getAccountsUseCase: GetAccountsUseCase,
    private val calculateStatsUseCase: CalculateStatsUseCase
) : ViewModel() {

    // UI State
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: kotlinx.coroutines.flow.StateFlow<HomeUiState> = _uiState

    // Stats
    val stats = calculateStatsUseCase()

    // Today's P&L
    val todaysPnl = getTradesUseCase().map { trades ->
        val today = LocalDateTime.now().toLocalDate()
        trades
            .filter { it.entryDateTime.toLocalDate() == today && it.netPnl != null }
            .sumOf { it.netPnl ?: 0.0 }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), 0.0)

    // Win rate today
    val todaysWinRate = getTradesUseCase().map { trades ->
        val today = LocalDateTime.now().toLocalDate()
        val todayTrades = trades.filter { it.entryDateTime.toLocalDate() == today && it.result != com.eight.journal.domain.model.TradeResult.OPEN }
        if (todayTrades.isEmpty()) 0.0 else {
            val wins = todayTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }
            (wins.toDouble() / todayTrades.size) * 100
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), 0.0)

    // Open trades count
    val openTradesCount = getTradesUseCase().map { trades ->
        trades.count { it.result == com.eight.journal.domain.model.TradeResult.OPEN }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), 0)

    // Default account balance
    val defaultAccountBalance = getAccountsUseCase().getDefault().map { account ->
        account?.currentBalance ?: 0.0
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), 0.0)

    // Recent trades (last 5)
    val recentTrades = getTradesUseCase().map { trades ->
        trades.take(5)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    init {
        // Load initial data
        loadData()
    }

    private fun loadData() {
        // Data loads automatically via flows
    }

    fun refresh() {
        // Trigger refresh - flows will re-emit
    }
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)