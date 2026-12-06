package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.UserSettings
import com.eight.journal.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(): Flow<UserSettings> = settingsRepository.get()

    suspend fun getSync(): UserSettings = settingsRepository.getSync()
}