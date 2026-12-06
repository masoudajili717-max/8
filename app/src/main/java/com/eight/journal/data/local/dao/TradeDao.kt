package com.eight.journal.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDateTime

@Dao
interface TradeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(trade: TradeEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(trades: List<TradeEntity>): List<Long>

    @Update
    suspend fun update(trade: TradeEntity): Int

    @Update
    suspend fun updateAll(trades: List<TradeEntity>): Int

    @Delete
    suspend fun delete(trade: TradeEntity): Int

    @Query("DELETE FROM trades WHERE id = :id")
    suspend fun deleteById(id: Long): Int

    @Query("SELECT * FROM trades WHERE id = :id")
    fun getById(id: Long): Flow<TradeEntity?>

    @Query("SELECT * FROM trades ORDER BY entryDateTime DESC")
    fun getAll(): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE accountId = :accountId ORDER BY entryDateTime DESC")
    fun getByAccountId(accountId: Long): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE symbol = :symbol ORDER BY entryDateTime DESC")
    fun getBySymbol(symbol: String): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE entryDateTime >= :start AND entryDateTime <= :end ORDER BY entryDateTime DESC")
    fun getByDateRange(start: LocalDateTime, end: LocalDateTime): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE session = :session ORDER BY entryDateTime DESC")
    fun getBySession(session: String): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE setupType = :setupType ORDER BY entryDateTime DESC")
    fun getBySetupType(setupType: String): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE exitDateTime IS NOT NULL ORDER BY entryDateTime DESC")
    fun getClosedTrades(): Flow<List<TradeEntity>>

    @Query("SELECT * FROM trades WHERE exitDateTime IS NULL ORDER BY entryDateTime DESC")
    fun getOpenTrades(): Flow<List<TradeEntity>>

    @Query("SELECT COUNT(*) FROM trades")
    suspend fun getCount(): Int

    @Query("SELECT SUM(netPnl) FROM trades WHERE exitDateTime IS NOT NULL")
    suspend fun getTotalPnl(): Double?

    @Query("SELECT COUNT(*) FROM trades WHERE exitDateTime IS NOT NULL AND netPnl > 0")
    suspend fun getWinCount(): Int

    @Query("SELECT COUNT(*) FROM trades WHERE exitDateTime IS NOT NULL AND netPnl < 0")
    suspend fun getLossCount(): Int

    @Query("SELECT AVG(rMultiple) FROM trades WHERE exitDateTime IS NOT NULL AND rMultiple IS NOT NULL")
    suspend fun getAvgRMultiple(): Double?

    @Query("SELECT MAX(drawdown) FROM (SELECT SUM(netPnl) OVER (ORDER BY entryDateTime ROWS UNBOUNDED PRECEDING) as running_total, (MAX(SUM(netPnl) OVER (ORDER BY entryDateTime ROWS UNBOUNDED PRECEDING)) OVER () - SUM(netPnl) OVER (ORDER BY entryDateTime ROWS UNBOUNDED PRECEDING)) as drawdown FROM trades WHERE exitDateTime IS NOT NULL)")
    suspend fun getMaxDrawdown(): Double?

    // For CSV export - get all trades with all fields
    @Query("SELECT * FROM trades ORDER BY entryDateTime DESC")
    suspend fun getAllForExport(): List<TradeEntity>
}