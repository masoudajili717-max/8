package com.eight.journal.domain.model

import kotlinx.datetime.LocalDateTime
import java.util.Locale

data class UserSettings(
    val initialBalance: Double = 10000.0,
    val baseCurrency: String = "USD",
    val themeMode: ThemeMode = ThemeMode.System,
    val locale: Locale = Locale.getDefault(),
    val biometricEnabled: Boolean = false,
    val autoLockTimeoutMinutes: Int = 5,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    fun copyWithTheme(theme: ThemeMode): UserSettings {
        return copy(themeMode = theme, updatedAt = LocalDateTime.now())
    }

    fun copyWithLocale(locale: Locale): UserSettings {
        return copy(locale = locale, updatedAt = LocalDateTime.now())
    }

    fun copyWithBiometric(enabled: Boolean): UserSettings {
        return copy(biometricEnabled = enabled, updatedAt = LocalDateTime.now())
    }

    fun copyWithBalance(balance: Double): UserSettings {
        return copy(initialBalance = balance, updatedAt = LocalDateTime.now())
    }
}