package com.eight.journal.data.repository

import com.eight.journal.data.local.dao.RuleDao
import com.eight.journal.data.local.entity.RuleEntity
import com.eight.journal.domain.model.Rule
import com.eight.journal.domain.repository.RuleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RuleRepositoryImpl @Inject constructor(
    private val ruleDao: RuleDao
) : RuleRepository {

    override suspend fun insert(rule: Rule): Long {
        val entity = RuleEntity.fromDomain(rule)
        return ruleDao.insert(entity)
    }

    override suspend fun update(rule: Rule) {
        val entity = RuleEntity.fromDomain(rule)
        ruleDao.update(entity)
    }

    override suspend fun delete(ruleId: Long) {
        ruleDao.deleteById(ruleId)
    }

    override fun getById(ruleId: Long): Flow<Rule?> {
        return ruleDao.getById(ruleId).map { it?.toDomain() }
    }

    override fun getActive(): Flow<List<Rule>> {
        return ruleDao.getActive().map { it.map { it.toDomain() } }
    }

    override fun getAll(): Flow<List<Rule>> {
        return ruleDao.getAll().map { it.map { it.toDomain() } }
    }

    override fun getByCategory(category: String): Flow<List<Rule>> {
        return ruleDao.getByCategory(category).map { it.map { it.toDomain() } }
    }
}