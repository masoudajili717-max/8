package com.eight.journal.domain.repository

import com.eight.journal.domain.model.Trade
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDateTime

interface TradeRepository {
    suspend fun insert(trade: Trade): Long
    suspend fun update(trade: Trade)
    suspend fun delete(tradeId: Long)
    fun getById(tradeId: Long): Flow<Trade?>
    fun getAll(): Flow<List<Trade>>
    fun getByAccountId(accountId: Long): Flow<List<Trade>>
    fun getBySymbol(symbol: String): Flow<List<Trade>>
    fun getByDateRange(start: LocalDateTime, end: LocalDateTime): Flow<List<Trade>>
    fun getBySession(session: String): Flow<List<Trade>>
    fun getBySetupType(setupType: String): Flow<List<Trade>>
    fun getClosedTrades(): Flow<List<Trade>>
    fun getOpenTrades(): Flow<List<Trade>>
    suspend fun getCount(): Int
    suspend fun getTotalPnl(): Double
    suspend fun getWinCount(): Int
    suspend fun getLossCount(): Int
    suspend fun getAvgRMultiple(): Double?
    suspend fun getMaxDrawdown(): Double?
    suspend fun getAllForExport(): List<Trade>
}