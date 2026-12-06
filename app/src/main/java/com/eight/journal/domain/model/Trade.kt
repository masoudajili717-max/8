package com.eight.journal.domain.model

import kotlinx.datetime.LocalDateTime

enum class TradeDirection {
    LONG, SHORT
}

enum class TradeResult {
    WIN, LOSS, BREAKEVEN, OPEN
}

enum class MentalState(val value: Int) {
    VERY_NEGATIVE(1),
    NEGATIVE(2),
    NEUTRAL(3),
    POSITIVE(4),
    VERY_POSITIVE(5);

    companion object {
        fun fromValue(value: Int): MentalState {
            return values().firstOrNull { it.value == value } ?: NEUTRAL
        }
    }
}

enum class RuleAdherence(val value: Int) {
    NONE(1),
    POOR(2),
    FAIR(3),
    GOOD(4),
    EXCELLENT(5);

    companion object {
        fun fromValue(value: Int): RuleAdherence {
            return values().firstOrNull { it.value == value } ?: FAIR
        }
    }
}

enum class ThemeMode {
    Light, Dark, System
}

data class Trade(
    val id: Long = 0,
    val accountId: Long,
    val symbol: String,
    val direction: TradeDirection,
    val entryDateTime: LocalDateTime,
    val entryPrice: Double,
    val exitDateTime: LocalDateTime? = null,
    val exitPrice: Double? = null,
    val size: Double,
    val stopLoss: Double? = null,
    val takeProfit: Double? = null,
    val fee: Double = 0.0,
    val netPnl: Double? = null,
    val rMultiple: Double? = null,
    val riskRewardRatio: Double? = null,
    val setupType: String? = null,
    val entryReason: String? = null,
    val exitReason: String? = null,
    val ruleAdherenceScore: RuleAdherence? = null,
    val preTradeMentalState: MentalState? = null,
    val postTradeMentalState: MentalState? = null,
    val session: String? = null,
    val screenshotPath: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    val result: TradeResult
        get() {
            if (exitDateTime == null || exitPrice == null) return TradeResult.OPEN
            val pnl = calculatePnl()
            return when {
                pnl > 0.01 -> TradeResult.WIN
                pnl < -0.01 -> TradeResult.LOSS
                else -> TradeResult.BREAKEVEN
            }
        }

    fun calculatePnl(): Double {
        if (exitPrice == null) return 0.0
        val grossPnl = when (direction) {
            TradeDirection.LONG -> (exitPrice!! - entryPrice) * size
            TradeDirection.SHORT -> (entryPrice - exitPrice!!) * size
        }
        return grossPnl - fee
    }

    fun calculateRMultiple(): Double? {
        if (stopLoss == null || exitPrice == null) return null
        val risk = when (direction) {
            TradeDirection.LONG -> entryPrice - stopLoss!!
            TradeDirection.SHORT -> stopLoss!! - entryPrice
        }
        if (risk <= 0) return null
        val reward = when (direction) {
            TradeDirection.LONG -> exitPrice!! - entryPrice
            TradeDirection.SHORT -> entryPrice - exitPrice!!
        }
        return reward / risk
    }

    fun calculateRiskRewardRatio(): Double? {
        if (stopLoss == null || takeProfit == null) return null
        val risk = when (direction) {
            TradeDirection.LONG -> entryPrice - stopLoss!!
            TradeDirection.SHORT -> stopLoss!! - entryPrice
        }
        val reward = when (direction) {
            TradeDirection.LONG -> takeProfit!! - entryPrice
            TradeDirection.SHORT -> entryPrice - takeProfit!!
        }
        if (risk <= 0) return null
        return reward / risk
    }

    fun copyWithCalculations(): Trade {
        return copy(
            netPnl = calculatePnl(),
            rMultiple = calculateRMultiple(),
            riskRewardRatio = calculateRiskRewardRatio(),
            updatedAt = LocalDateTime.now()
        )
    }
}