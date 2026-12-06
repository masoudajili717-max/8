package com.eight.journal.domain.repository

import com.eight.journal.domain.model.Rule
import kotlinx.coroutines.flow.Flow

interface RuleRepository {
    suspend fun insert(rule: Rule): Long
    suspend fun update(rule: Rule)
    suspend fun delete(ruleId: Long)
    fun getById(ruleId: Long): Flow<Rule?>
    fun getActive(): Flow<List<Rule>>
    fun getAll(): Flow<List<Rule>>
    fun getByCategory(category: String): Flow<List<Rule>>
}