package com.eight.journal.domain.repository

import com.eight.journal.domain.model.SetupTag
import kotlinx.coroutines.flow.Flow

interface SetupTagRepository {
    suspend fun insert(tag: SetupTag): Long
    suspend fun update(tag: SetupTag)
    suspend fun delete(tagId: Long)
    fun getById(tagId: Long): Flow<SetupTag?>
    fun getActive(): Flow<List<SetupTag>>
    fun getAll(): Flow<List<SetupTag>>
}