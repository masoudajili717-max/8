package com.eight.journal.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.UserSettings
import com.eight.journal.domain.usecase.GetSettingsUseCase
import com.eight.journal.domain.usecase.UpdateSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val updateSettingsUseCase: UpdateSettingsUseCase
) : ViewModel() {

    val settings = getSettingsUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), UserSettings())

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: kotlinx.coroutines.flow.StateFlow<SettingsUiState> = _uiState

    fun updateThemeMode(themeMode: com.eight.journal.domain.model.ThemeMode) {
        val current = settings.value
        updateSettingsUseCase(current.copyWithTheme(themeMode))
    }

    fun updateLocale(locale: java.util.Locale) {
        val current = settings.value
        updateSettingsUseCase(current.copyWithLocale(locale))
    }

    fun updateBiometricEnabled(enabled: Boolean) {
        val current = settings.value
        updateSettingsUseCase(current.copyWithBiometric(enabled))
    }

    fun updateInitialBalance(balance: Double) {
        val current = settings.value
        updateSettingsUseCase(current.copyWithBalance(balance))
    }

    fun updateAutoLockTimeout(minutes: Int) {
        val current = settings.value
        updateSettingsUseCase(current.copy(autoLockTimeoutMinutes = minutes, updatedAt = kotlinx.datetime.LocalDateTime.now()))
    }
}

data class SettingsUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val showingLanguageDialog: Boolean = false,
    val showingThemeDialog: Boolean = false,
    val showingBiometricSetup: Boolean = false,
    val showingExportDialog: Boolean = false
)