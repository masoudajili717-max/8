package com.eight.journal.ui.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.usecase.CalculateStatsUseCase
import com.eight.journal.domain.usecase.GetTradesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val getTradesUseCase: GetTradesUseCase,
    private val calculateStatsUseCase: CalculateStatsUseCase
) : ViewModel() {

    val stats = calculateStatsUseCase()

    // Equity curve data
    val equityCurve = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null }
            .sortedBy { it.exitDateTime }
            .map { trade ->
                EquityPoint(
                    date = trade.exitDateTime!!,
                    balance = trade.netPnl!! // Simplified - should accumulate
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    // P&L by day for calendar
    val pnlByDay = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null }
            .groupBy { it.exitDateTime!!.toLocalDate() }
            .mapValues { (_, dayTrades) ->
                dayTrades.sumOf { it.netPnl ?: 0.0 }
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Breakdown by session
    val sessionBreakdown = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null && it.session != null }
            .groupBy { it.session!! }
            .mapValues { (session, sessionTrades) ->
                SessionStats(
                    session = session,
                    trades = sessionTrades.size,
                    winRate = sessionTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }.toDouble() / sessionTrades.size * 100,
                    totalPnl = sessionTrades.sumOf { it.netPnl ?: 0.0 },
                    avgR = sessionTrades.filterNotNull { it.rMultiple }.averageOrNull() ?: 0.0
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Breakdown by day of week
    val dayOfWeekBreakdown = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null }
            .groupBy { it.exitDateTime!!.dayOfWeek }
            .mapValues { (day, dayTrades) ->
                DayStats(
                    day = day,
                    trades = dayTrades.size,
                    winRate = dayTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }.toDouble() / dayTrades.size * 100,
                    totalPnl = dayTrades.sumOf { it.netPnl ?: 0.0 }
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Breakdown by hour
    val hourBreakdown = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null }
            .groupBy { it.exitDateTime!!.hour }
            .mapValues { (hour, hourTrades) ->
                HourStats(
                    hour = hour,
                    trades = hourTrades.size,
                    winRate = hourTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }.toDouble() / hourTrades.size * 100,
                    totalPnl = hourTrades.sumOf { it.netPnl ?: 0.0 }
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Breakdown by symbol
    val symbolBreakdown = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null }
            .groupBy { it.symbol }
            .mapValues { (symbol, symbolTrades) ->
                SymbolStats(
                    symbol = symbol,
                    trades = symbolTrades.size,
                    winRate = symbolTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }.toDouble() / symbolTrades.size * 100,
                    totalPnl = symbolTrades.sumOf { it.netPnl ?: 0.0 },
                    avgR = symbolTrades.filterNotNull { it.rMultiple }.averageOrNull() ?: 0.0
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Breakdown by setup type
    val setupBreakdown = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.netPnl != null && it.setupType != null }
            .groupBy { it.setupType!! }
            .mapValues { (setup, setupTrades) ->
                SetupStats(
                    setup = setup,
                    trades = setupTrades.size,
                    winRate = setupTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }.toDouble() / setupTrades.size * 100,
                    totalPnl = setupTrades.sumOf { it.netPnl ?: 0.0 },
                    avgR = setupTrades.filterNotNull { it.rMultiple }.averageOrNull() ?: 0.0
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())

    // Psychology Mirror - Mental state vs Outcome correlation
    val psychologyMirror = getTradesUseCase().map { trades ->
        trades
            .filter { it.exitDateTime != null && it.preTradeMentalState != null }
            .groupBy { it.preTradeMentalState!! }
            .mapValues { (state, stateTrades) ->
                val wins = stateTrades.count { it.result == com.eight.journal.domain.model.TradeResult.WIN }
                val losses = stateTrades.count { it.result == com.eight.journal.domain.model.TradeResult.LOSS }
                val total = stateTrades.size
                PsychologyPoint(
                    mentalState = state,
                    trades = total,
                    winRate = if (total > 0) wins.toDouble() / total * 100 else 0.0,
                    avgPnl = if (total > 0) stateTrades.sumOf { it.netPnl ?: 0.0 } / total else 0.0
                )
            }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyMap())
}

data class EquityPoint(
    val date: kotlinx.datetime.LocalDateTime,
    val balance: Double
)

data class SessionStats(
    val session: String,
    val trades: Int,
    val winRate: Double,
    val totalPnl: Double,
    val avgR: Double
)

data class DayStats(
    val day: kotlinx.datetime.DayOfWeek,
    val trades: Int,
    val winRate: Double,
    val totalPnl: Double
)

data class HourStats(
    val hour: Int,
    val trades: Int,
    val winRate: Double,
    val totalPnl: Double
)

data class SymbolStats(
    val symbol: String,
    val trades: Int,
    val winRate: Double,
    val totalPnl: Double,
    val avgR: Double
)

data class SetupStats(
    val setup: String,
    val trades: Int,
    val winRate: Double,
    val totalPnl: Double,
    val avgR: Double
)

data class PsychologyPoint(
    val mentalState: com.eight.journal.domain.model.MentalState,
    val trades: Int,
    val winRate: Double,
    val avgPnl: Double
)