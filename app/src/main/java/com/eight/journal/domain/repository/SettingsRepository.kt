package com.eight.journal.domain.repository

import com.eight.journal.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    suspend fun insert(settings: UserSettings)
    suspend fun update(settings: UserSettings)
    fun get(): Flow<UserSettings>
    suspend fun getSync(): UserSettings
}