package com.eight.journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import com.eight.journal.data.local.converter.TradeDirectionConverter
import com.eight.journal.data.local.converter.TradeResultConverter
import com.eight.journal.data.local.converter.MentalStateConverter
import com.eight.journal.data.local.converter.RuleAdherenceConverter
import com.eight.journal.domain.model.TradeDirection
import com.eight.journal.domain.model.TradeResult
import com.eight.journal.domain.model.MentalState
import com.eight.journal.domain.model.RuleAdherence
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "trades")
@TypeConverters(
    DateTimeConverter::class,
    TradeDirectionConverter::class,
    TradeResultConverter::class,
    MentalStateConverter::class,
    RuleAdherenceConverter::class
)
data class TradeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val accountId: Long,
    val symbol: String,
    val direction: TradeDirection,
    val entryDateTime: LocalDateTime,
    val entryPrice: Double,
    val exitDateTime: LocalDateTime?,
    val exitPrice: Double?,
    val size: Double,
    val stopLoss: Double?,
    val takeProfit: Double?,
    val fee: Double,
    val netPnl: Double?,
    val rMultiple: Double?,
    val riskRewardRatio: Double?,
    val setupType: String?,
    val entryReason: String?,
    val exitReason: String?,
    val ruleAdherenceScore: RuleAdherence?,
    val preTradeMentalState: MentalState?,
    val postTradeMentalState: MentalState?,
    val session: String?,
    val screenshotPath: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun toDomain(): com.eight.journal.domain.model.Trade {
        return com.eight.journal.domain.model.Trade(
            id = id,
            accountId = accountId,
            symbol = symbol,
            direction = direction,
            entryDateTime = entryDateTime,
            entryPrice = entryPrice,
            exitDateTime = exitDateTime,
            exitPrice = exitPrice,
            size = size,
            stopLoss = stopLoss,
            takeProfit = takeProfit,
            fee = fee,
            netPnl = netPnl,
            rMultiple = rMultiple,
            riskRewardRatio = riskRewardRatio,
            setupType = setupType,
            entryReason = entryReason,
            exitReason = exitReason,
            ruleAdherenceScore = ruleAdherenceScore,
            preTradeMentalState = preTradeMentalState,
            postTradeMentalState = postTradeMentalState,
            session = session,
            screenshotPath = screenshotPath,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(trade: com.eight.journal.domain.model.Trade): TradeEntity {
            return TradeEntity(
                id = trade.id,
                accountId = trade.accountId,
                symbol = trade.symbol,
                direction = trade.direction,
                entryDateTime = trade.entryDateTime,
                entryPrice = trade.entryPrice,
                exitDateTime = trade.exitDateTime,
                exitPrice = trade.exitPrice,
                size = trade.size,
                stopLoss = trade.stopLoss,
                takeProfit = trade.takeProfit,
                fee = trade.fee,
                netPnl = trade.netPnl,
                rMultiple = trade.rMultiple,
                riskRewardRatio = trade.riskRewardRatio,
                setupType = trade.setupType,
                entryReason = trade.entryReason,
                exitReason = trade.exitReason,
                ruleAdherenceScore = trade.ruleAdherenceScore,
                preTradeMentalState = trade.preTradeMentalState,
                postTradeMentalState = trade.postTradeMentalState,
                session = trade.session,
                screenshotPath = trade.screenshotPath,
                createdAt = trade.createdAt,
                updatedAt = trade.updatedAt
            )
        }
    }
}