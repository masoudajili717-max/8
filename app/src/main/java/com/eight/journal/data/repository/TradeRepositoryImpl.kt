package com.eight.journal.data.repository

import com.eight.journal.data.local.dao.TradeDao
import com.eight.journal.data.local.entity.TradeEntity
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

class TradeRepositoryImpl @Inject constructor(
    private val tradeDao: TradeDao
) : TradeRepository {

    override suspend fun insert(trade: Trade): Long {
        val entity = TradeEntity.fromDomain(trade.copyWithCalculations())
        return tradeDao.insert(entity)
    }

    override suspend fun update(trade: Trade) {
        val entity = TradeEntity.fromDomain(trade.copyWithCalculations())
        tradeDao.update(entity)
    }

    override suspend fun delete(tradeId: Long) {
        tradeDao.deleteById(tradeId)
    }

    override fun getById(tradeId: Long): Flow<Trade?> {
        return tradeDao.getById(tradeId).map { it?.toDomain() }
    }

    override fun getAll(): Flow<List<Trade>> {
        return tradeDao.getAll().map { it.map { it.toDomain() } }
    }

    override fun getByAccountId(accountId: Long): Flow<List<Trade>> {
        return tradeDao.getByAccountId(accountId).map { it.map { it.toDomain() } }
    }

    override fun getBySymbol(symbol: String): Flow<List<Trade>> {
        return tradeDao.getBySymbol(symbol).map { it.map { it.toDomain() } }
    }

    override fun getByDateRange(start: LocalDateTime, end: LocalDateTime): Flow<List<Trade>> {
        return tradeDao.getByDateRange(start, end).map { it.map { it.toDomain() } }
    }

    override fun getBySession(session: String): Flow<List<Trade>> {
        return tradeDao.getBySession(session).map { it.map { it.toDomain() } }
    }

    override fun getBySetupType(setupType: String): Flow<List<Trade>> {
        return tradeDao.getBySetupType(setupType).map { it.map { it.toDomain() } }
    }

    override fun getClosedTrades(): Flow<List<Trade>> {
        return tradeDao.getClosedTrades().map { it.map { it.toDomain() } }
    }

    override fun getOpenTrades(): Flow<List<Trade>> {
        return tradeDao.getOpenTrades().map { it.map { it.toDomain() } }
    }

    override suspend fun getCount(): Int {
        return tradeDao.getCount()
    }

    override suspend fun getTotalPnl(): Double {
        return tradeDao.getTotalPnl() ?: 0.0
    }

    override suspend fun getWinCount(): Int {
        return tradeDao.getWinCount()
    }

    override suspend fun getLossCount(): Int {
        return tradeDao.getLossCount()
    }

    override suspend fun getAvgRMultiple(): Double? {
        return tradeDao.getAvgRMultiple()
    }

    override suspend fun getMaxDrawdown(): Double? {
        return tradeDao.getMaxDrawdown()
    }

    override suspend fun getAllForExport(): List<Trade> {
        return tradeDao.getAllForExport().map { it.toDomain() }
    }
}