package com.eight.journal.data.repository

import com.eight.journal.data.local.dao.AccountDao
import com.eight.journal.data.local.entity.AccountEntity
import com.eight.journal.domain.model.Account
import com.eight.journal.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    private val accountDao: AccountDao
) : AccountRepository {

    override suspend fun insert(account: Account): Long {
        val entity = AccountEntity.fromDomain(account)
        return accountDao.insert(entity)
    }

    override suspend fun update(account: Account) {
        val entity = AccountEntity.fromDomain(account)
        accountDao.update(entity)
    }

    override suspend fun delete(accountId: Long) {
        accountDao.deleteById(accountId)
    }

    override fun getById(accountId: Long): Flow<Account?> {
        return accountDao.getById(accountId).map { it?.toDomain() }
    }

    override fun getDefault(): Flow<Account?> {
        return accountDao.getDefault().map { it?.toDomain() }
    }

    override fun getAll(): Flow<List<Account>> {
        return accountDao.getAll().map { it.map { it.toDomain() } }
    }

    override fun getByCurrency(currency: String): Flow<List<Account>> {
        return accountDao.getByCurrency(currency).map { it.map { it.toDomain() } }
    }
}