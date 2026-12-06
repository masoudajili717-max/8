package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

data class TradeStats(
    val totalTrades: Int = 0,
    val closedTrades: Int = 0,
    val openTrades: Int = 0,
    val winCount: Int = 0,
    val lossCount: Int = 0,
    val breakevenCount: Int = 0,
    val winRate: Double = 0.0,
    val totalPnl: Double = 0.0,
    val avgPnl: Double = 0.0,
    val avgWin: Double = 0.0,
    val avgLoss: Double = 0.0,
    val profitFactor: Double = 0.0,
    val avgRMultiple: Double = 0.0,
    val maxDrawdown: Double = 0.0,
    val expectancy: Double = 0.0,
    val sharpeRatio: Double = 0.0
)

class CalculateStatsUseCase @Inject constructor(
    private val tradeRepository: TradeRepository
) {
    operator fun invoke(): Flow<TradeStats> {
        return combine(
            tradeRepository.getAll(),
            tradeRepository.getClosedTrades()
        ) { allTrades, closedTrades ->
            calculate(allTrades, closedTrades)
        }
    }

    private fun calculate(allTrades: List<Trade>, closedTrades: List<Trade>): TradeStats {
        if (closedTrades.isEmpty()) {
            return TradeStats(
                totalTrades = allTrades.size,
                openTrades = allTrades.size - closedTrades.size
            )
        }

        val wins = closedTrades.filter { it.result == TradeResult.WIN }
        val losses = closedTrades.filter { it.result == TradeResult.LOSS }
        val breakevens = closedTrades.filter { it.result == TradeResult.BREAKEVEN }

        val winCount = wins.size
        val lossCount = losses.size
        val totalClosed = closedTrades.size
        val winRate = if (totalClosed > 0) winCount.toDouble() / totalClosed * 100 else 0.0

        val totalPnl = closedTrades.sumOf { it.netPnl ?: 0.0 }
        val avgPnl = if (totalClosed > 0) totalPnl / totalClosed else 0.0

        val avgWin = if (wins.isNotEmpty()) wins.averageOf { it.netPnl ?: 0.0 } else 0.0
        val avgLoss = if (losses.isNotEmpty()) losses.averageOf { it.netPnl ?: 0.0 } else 0.0

        val grossProfit = wins.sumOf { it.netPnl ?: 0.0 }
        val grossLoss = losses.sumOf { (it.netPnl ?: 0.0).absoluteValue }
        val profitFactor = if (grossLoss > 0) grossProfit / grossLoss else if (grossProfit > 0) Double.POSITIVE_INFINITY else 0.0

        val avgRMultiple = closedTrades.filterNotNull { it.rMultiple }.averageOrNull() ?: 0.0

        val maxDrawdown = calculateMaxDrawdown(closedTrades)

        val expectancy = (winRate / 100 * avgWin) - ((1 - winRate / 100) * avgLoss.absoluteValue)

        val sharpeRatio = calculateSharpeRatio(closedTrades)

        return TradeStats(
            totalTrades = allTrades.size,
            closedTrades = totalClosed,
            openTrades = allTrades.size - totalClosed,
            winCount = winCount,
            lossCount = lossCount,
            breakevenCount = breakevens.size,
            winRate = winRate,
            totalPnl = totalPnl,
            avgPnl = avgPnl,
            avgWin = avgWin,
            avgLoss = avgLoss,
            profitFactor = profitFactor,
            avgRMultiple = avgRMultiple,
            maxDrawdown = maxDrawdown,
            expectancy = expectancy,
            sharpeRatio = sharpeRatio
        )
    }

    private fun calculateMaxDrawdown(trades: List<Trade>): Double {
        var peak = 0.0
        var maxDD = 0.0
        var running = 0.0

        trades.sortedBy { it.entryDateTime }.forEach { trade ->
            running += trade.netPnl ?: 0.0
            if (running > peak) peak = running
            val dd = peak - running
            if (dd > maxDD) maxDD = dd
        }
        return maxDD
    }

    private fun calculateSharpeRatio(trades: List<Trade>): Double {
        val returns = trades.mapNotNull { it.netPnl }.filter { it != 0.0 }
        if (returns.size < 2) return 0.0
        val mean = returns.average()
        val stdDev = Math.sqrt(returns.map { (it - mean).pow(2) }.average())
        return if (stdDev > 0) mean / stdDev else 0.0
    }
}