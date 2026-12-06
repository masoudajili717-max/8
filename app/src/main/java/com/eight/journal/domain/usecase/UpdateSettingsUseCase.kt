package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.UserSettings
import com.eight.journal.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(settings: UserSettings) = settingsRepository.update(settings)
}