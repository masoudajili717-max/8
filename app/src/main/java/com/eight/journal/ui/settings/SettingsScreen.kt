package com.eight.journal.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eight.journal.ui.components.GlassCard
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.isDarkTheme

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onNavigateToLanguage: () -> Unit,
    onNavigateToTheme: () -> Unit,
    onNavigateToBiometric: () -> Unit,
    onNavigateToExport: () -> Unit
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()

    val isDark = isDarkTheme()
    val colors = EightColors()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Text(
            text = stringResource(com.eight.journal.R.string.settings_title),
            style = EightTypography.displaySmall,
            color = colors.primary,
            modifier = Modifier.fillMaxWidth()
        )

        // General Section
        SettingsSection(title = stringResource(com.eight.journal.R.string.general)) {
            SettingsRow(
                title = stringResource(com.eight.journal.R.string.initial_balance),
                subtitle = stringResource(com.eight.journal.R.string.initial_balance_desc),
                content = {
                    TextField(
                        value = settings.initialBalance.toString(),
                        onValueChange = { viewModel.updateInitialBalance(it.toDoubleOrNull() ?: 0.0) },
                        modifier = Modifier.width(120.dp),
                        label = { Text(text = "USD", style = EightTypography.bodyMedium) },
                        singleLine = true,
                        keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                        )
                    )
                }
            )

            SettingsRow(
                title = stringResource(com.eight.journal.R.string.base_currency),
                subtitle = stringResource(com.eight.journal.R.string.base_currency_desc),
                content = {
                    Text(
                        text = settings.baseCurrency,
                        style = EightTypography.bodyMedium,
                        color = colors.onSurface,
                        modifier = Modifier
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .background(colors.surfaceContainerHighest)
                            .clip(com.eight.journal.ui.theme.GlassCardShape)
                    )
                }
            )
        }

        // Appearance Section
        SettingsSection(title = stringResource(com.eight.journal.R.string.appearance)) {
            SettingsRow(
                title = stringResource(com.eight.journal.R.string.theme),
                subtitle = stringResource(com.eight.journal.R.string.theme_desc),
                content = {
                    ThemeSelector(
                        currentTheme = settings.themeMode,
                        onThemeChange = { viewModel.updateThemeMode(it) }
                    )
                }
            )

            SettingsRow(
                title = stringResource(com.eight.journal.R.string.language),
                subtitle = stringResource(com.eight.journal.R.string.language_desc),
                content = {
                    LanguageSelector(
                        currentLocale = settings.locale,
                        onLocaleChange = { viewModel.updateLocale(it) }
                    )
                }
            )
        }

        // Security Section
        SettingsSection(title = stringResource(com.eight.journal.R.string.security)) {
            SettingsRow(
                title = stringResource(com.eight.journal.R.string.biometric_lock),
                subtitle = stringResource(com.eight.journal.R.string.biometric_lock_desc),
                content = {
                    Switch(
                        checked = settings.biometricEnabled,
                        onCheckedChange = { viewModel.updateBiometricEnabled(it) },
                        colors = androidx.compose.material3.SwitchDefaults.colors(
                            thumbColor = colors.primary,
                            trackColor = colors.primaryContainer
                        )
                    )
                }
            )

            SettingsRow(
                title = stringResource(com.eight.journal.R.string.auto_lock_timeout),
                subtitle = stringResource(com.eight.journal.R.string.auto_lock_timeout_desc),
                content = {
                    Text(
                        text = "${settings.autoLockTimeoutMinutes} ${stringResource(com.eight.journal.R.string.minutes)}",
                        style = EightTypography.bodyMedium,
                        color = colors.onSurface,
                        modifier = Modifier
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .background(colors.surfaceContainerHighest)
                            .clip(com.eight.journal.ui.theme.GlassCardShape)
                    )
                }
            )
        }

        // Data Section
        SettingsSection(title = stringResource(com.eight.journal.R.string.data)) {
            SettingsRow(
                title = stringResource(com.eight.journal.R.string.export_data),
                subtitle = stringResource(com.eight.journal.R.string.export_data_desc),
                content = {
                    GlassCard(
                        modifier = Modifier
                            .height(40.dp)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        onClick = onNavigateToExport
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(com.eight.journal.R.string.export_csv),
                                style = EightTypography.labelMedium,
                                color = colors.onSurface
                            )
                        }
                    }
                }
            )

            SettingsRow(
                title = stringResource(com.eight.journal.R.string.backup_restore),
                subtitle = stringResource(com.eight.journal.R.string.backup_restore_desc),
                content = {
                    GlassCard(
                        modifier = Modifier
                            .height(40.dp)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        onClick = { /* show backup dialog */ }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(com.eight.journal.R.string.backup_now),
                                style = EightTypography.labelMedium,
                                color = colors.onSurface
                            )
                        }
                    }
                }
            )
        }

        // About Section
        SettingsSection(title = stringResource(com.eight.journal.R.string.about)) {
            SettingsRow(
                title = stringResource(com.eight.journal.R.string.version),
                subtitle = stringResource(com.eight.journal.R.string.version_desc),
                content = {
                    Text(
                        text = "1.0.0",
                        style = EightTypography.bodyMedium,
                        color = colors.onSurfaceVariant
                    )
                }
            )

            SettingsRow(
                title = stringResource(com.eight.journal.R.string.privacy_policy),
                subtitle = stringResource(com.eight.journal.R.string.privacy_policy_desc),
                content = {
                    Text(
                        text = stringResource(com.eight.journal.R.string.offline_only),
                        style = EightTypography.bodySmall,
                        color = colors.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            )
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().padding(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = EightTypography.titleMedium,
                color = colors.onSurface,
                modifier = Modifier.fillMaxWidth()
            )
            content()
        }
    }
}

@Composable
fun SettingsRow(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = EightTypography.bodyMedium,
                color = colors.onSurface
            )
            Text(
                text = subtitle,
                style = EightTypography.bodySmall,
                color = colors.onSurfaceVariant
            )
        }
        content()
    }
}

@Composable
fun ThemeSelector(
    currentTheme: com.eight.journal.domain.model.ThemeMode,
    onThemeChange: (com.eight.journal.domain.model.ThemeMode) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        com.eight.journal.domain.model.ThemeMode.values().forEach { theme ->
            val isSelected = currentTheme == theme
            GlassCard(
                modifier = Modifier.weight(1f).height(40.dp).padding(4.dp),
                onClick = { onThemeChange(theme) }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = when (theme) {
                            com.eight.journal.domain.model.ThemeMode.Light -> "☀️"
                            com.eight.journal.domain.model.ThemeMode.Dark -> "🌙"
                            com.eight.journal.domain.model.ThemeMode.System -> "📱"
                        },
                        style = EightTypography.labelMedium,
                        color = if (isSelected) colors.primary else colors.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun LanguageSelector(
    currentLocale: java.util.Locale,
    onLocaleChange: (java.util.Locale) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf(
            java.util.Locale("en") to "English",
            java.util.Locale("fa") to "فارسی"
        ).forEach { (locale, label) ->
            val isSelected = currentLocale.language == locale.language
            GlassCard(
                modifier = Modifier.weight(1f).height(40.dp).padding(4.dp),
                onClick = { onLocaleChange(locale) }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = EightTypography.labelMedium,
                        color = if (isSelected) colors.primary else colors.onSurfaceVariant
                    )
                }
            }
        }
    }
}