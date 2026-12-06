package com.eight.journal.data.repository

import com.eight.journal.data.local.dao.SettingsDao
import com.eight.journal.data.local.entity.SettingsEntity
import com.eight.journal.domain.model.UserSettings
import com.eight.journal.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val settingsDao: SettingsDao
) : SettingsRepository {

    override suspend fun insert(settings: UserSettings) {
        val entity = SettingsEntity.fromDomain(settings)
        settingsDao.insert(entity)
    }

    override suspend fun update(settings: UserSettings) {
        val entity = SettingsEntity.fromDomain(settings)
        settingsDao.update(entity)
    }

    override fun get(): Flow<UserSettings> {
        return settingsDao.get().map { it?.toDomain() ?: UserSettings() }
    }

    override suspend fun getSync(): UserSettings {
        return settingsDao.getSync()?.toDomain() ?: UserSettings()
    }
}