package com.eight.journal.domain.repository

import com.eight.journal.domain.model.Account
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    suspend fun insert(account: Account): Long
    suspend fun update(account: Account)
    suspend fun delete(accountId: Long)
    fun getById(accountId: Long): Flow<Account?>
    fun getDefault(): Flow<Account?>
    fun getAll(): Flow<List<Account>>
    fun getByCurrency(currency: String): Flow<List<Account>>
}