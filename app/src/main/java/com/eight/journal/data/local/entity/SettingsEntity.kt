package com.eight.journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.eight.journal.data.local.converter.DateTimeConverter
import com.eight.journal.data.local.converter.ThemeModeConverter
import com.eight.journal.data.local.converter.LocaleConverter
import com.eight.journal.domain.model.ThemeMode
import kotlinx.datetime.LocalDateTime
import java.util.Locale

@Entity(tableName = "settings")
@TypeConverters(DateTimeConverter::class, ThemeModeConverter::class, LocaleConverter::class)
data class SettingsEntity(
    @PrimaryKey val id: Int = 1,
    val initialBalance: Double,
    val baseCurrency: String,
    val themeMode: ThemeMode,
    val locale: Locale,
    val biometricEnabled: Boolean,
    val autoLockTimeoutMinutes: Int,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    fun toDomain(): com.eight.journal.domain.model.UserSettings {
        return com.eight.journal.domain.model.UserSettings(
            initialBalance = initialBalance,
            baseCurrency = baseCurrency,
            themeMode = themeMode,
            locale = locale,
            biometricEnabled = biometricEnabled,
            autoLockTimeoutMinutes = autoLockTimeoutMinutes,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    companion object {
        fun fromDomain(settings: com.eight.journal.domain.model.UserSettings): SettingsEntity {
            return SettingsEntity(
                id = 1,
                initialBalance = settings.initialBalance,
                baseCurrency = settings.baseCurrency,
                themeMode = settings.themeMode,
                locale = settings.locale,
                biometricEnabled = settings.biometricEnabled,
                autoLockTimeoutMinutes = settings.autoLockTimeoutMinutes,
                createdAt = settings.createdAt,
                updatedAt = settings.updatedAt
            )
        }

        fun default(): SettingsEntity {
            val now = LocalDateTime.now()
            return SettingsEntity(
                id = 1,
                initialBalance = 10000.0,
                baseCurrency = "USD",
                themeMode = ThemeMode.System,
                locale = Locale.getDefault(),
                biometricEnabled = false,
                autoLockTimeoutMinutes = 5,
                createdAt = now,
                updatedAt = now
            )
        }
    }
}