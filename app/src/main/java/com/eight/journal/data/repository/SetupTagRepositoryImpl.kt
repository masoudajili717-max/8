package com.eight.journal.data.repository

import com.eight.journal.data.local.dao.SetupTagDao
import com.eight.journal.data.local.entity.SetupTagEntity
import com.eight.journal.domain.model.SetupTag
import com.eight.journal.domain.repository.SetupTagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SetupTagRepositoryImpl @Inject constructor(
    private val setupTagDao: SetupTagDao
) : SetupTagRepository {

    override suspend fun insert(tag: SetupTag): Long {
        val entity = SetupTagEntity.fromDomain(tag)
        return setupTagDao.insert(entity)
    }

    override suspend fun update(tag: SetupTag) {
        val entity = SetupTagEntity.fromDomain(tag)
        setupTagDao.update(entity)
    }

    override suspend fun delete(tagId: Long) {
        setupTagDao.deleteById(tagId)
    }

    override fun getById(tagId: Long): Flow<SetupTag?> {
        return setupTagDao.getById(tagId).map { it?.toDomain() }
    }

    override fun getActive(): Flow<List<SetupTag>> {
        return setupTagDao.getActive().map { it.map { it.toDomain() } }
    }

    override fun getAll(): Flow<List<SetupTag>> {
        return setupTagDao.getAll().map { it.map { it.toDomain() } }
    }
}