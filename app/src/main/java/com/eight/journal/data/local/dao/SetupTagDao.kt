package com.eight.journal.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface SetupTagDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tag: SetupTagEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tags: List<SetupTagEntity>): List<Long>

    @Update
    suspend fun update(tag: SetupTagEntity): Int

    @Update
    suspend fun updateAll(tags: List<SetupTagEntity>): Int

    @Delete
    suspend fun delete(tag: SetupTagEntity): Int

    @Query("DELETE FROM setup_tags WHERE id = :id")
    suspend fun deleteById(id: Long): Int

    @Query("SELECT * FROM setup_tags WHERE id = :id")
    fun getById(id: Long): Flow<SetupTagEntity?>

    @Query("SELECT * FROM setup_tags WHERE isActive = 1 ORDER BY name ASC")
    fun getActive(): Flow<List<SetupTagEntity>>

    @Query("SELECT * FROM setup_tags ORDER BY name ASC")
    fun getAll(): Flow<List<SetupTagEntity>>
}