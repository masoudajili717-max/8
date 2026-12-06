package com.eight.journal.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface RuleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rule: RuleEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(rules: List<RuleEntity>): List<Long>

    @Update
    suspend fun update(rule: RuleEntity): Int

    @Update
    suspend fun updateAll(rules: List<RuleEntity>): Int

    @Delete
    suspend fun delete(rule: RuleEntity): Int

    @Query("DELETE FROM rules WHERE id = :id")
    suspend fun deleteById(id: Long): Int

    @Query("SELECT * FROM rules WHERE id = :id")
    fun getById(id: Long): Flow<RuleEntity?>

    @Query("SELECT * FROM rules WHERE isActive = 1 ORDER BY createdAt DESC")
    fun getActive(): Flow<List<RuleEntity>>

    @Query("SELECT * FROM rules ORDER BY createdAt DESC")
    fun getAll(): Flow<List<RuleEntity>>

    @Query("SELECT * FROM rules WHERE category = :category AND isActive = 1 ORDER BY createdAt DESC")
    fun getByCategory(category: String): Flow<List<RuleEntity>>
}