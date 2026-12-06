package com.eight.journal.ui.trades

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
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import kotlinx.coroutines.flow.combine

@Composable
fun AddTradeScreen(
    modifier: Modifier = Modifier,
    viewModel: AddTradeViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    tradeId: Long = 0,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    val formState by viewModel.formState.collectAsStateWithLifecycle()
    val accounts by viewModel.accounts.collectAsStateWithLifecycle()
    val activeRules by viewModel.activeRules.collectAsStateWithLifecycle()
    val activeSetupTags by viewModel.activeSetupTags.collectAsStateWithLifecycle()

    val isDark = isDarkTheme()
    val colors = EightColors()

    // Load trade if editing
    androidx.compose.runtime.LaunchedEffect(tradeId) {
        if (tradeId > 0) {
            // In a real app, you'd fetch the trade by ID here
            // For now, we'll rely on the viewModel.loadTrade being called from the nav graph
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (tradeId > 0) stringResource(com.eight.journal.R.string.edit_trade) else stringResource(com.eight.journal.R.string.add_trade),
                style = EightTypography.displaySmall,
                color = colors.primary
            )
            IconButton(onClick = onCancel) {
                Icon(
                    imageVector = androidx.compose.material.icons.filled.Close,
                    contentDescription = stringResource(com.eight.journal.R.string.cancel),
                    tint = colors.onSurfaceVariant
                )
            }
        }

        // Form in scrollable column
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Required Fields Section
            SectionHeader(title = stringResource(com.eight.journal.R.string.required_fields))

            // Symbol
            TextField(
                value = formState.symbol,
                onValueChange = { viewModel.updateSymbol(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.symbol), style = EightTypography.bodyMedium) },
                singleLine = true,
                textStyle = EightTypography.bodyLarge,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    capitalization = androidx.compose.ui.text.input.KeyboardCapitalization.Characters
                )
            )

            // Direction
            DirectionSelector(
                selectedDirection = formState.direction,
                onDirectionChange = { viewModel.updateDirection(it) }
            )

            // Entry Date/Time
            DateTimeField(
                label = stringResource(com.eight.journal.R.string.entry_datetime),
                value = formState.entryDateTime,
                onValueChange = { viewModel.updateEntryDateTime(it) }
            )

            // Entry Price
            TextField(
                value = formState.entryPrice,
                onValueChange = { viewModel.updateEntryPrice(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.entry_price), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Size
            TextField(
                value = formState.size,
                onValueChange = { viewModel.updateSize(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.size), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Stop Loss
            TextField(
                value = formState.stopLoss,
                onValueChange = { viewModel.updateStopLoss(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.stop_loss), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Take Profit
            TextField(
                value = formState.takeProfit,
                onValueChange = { viewModel.updateTakeProfit(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.take_profit), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Fee
            TextField(
                value = formState.fee,
                onValueChange = { viewModel.updateFee(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.fee), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Optional Fields Section
            SectionHeader(title = stringResource(com.eight.journal.R.string.optional_fields))

            // Exit Date/Time
            DateTimeField(
                label = stringResource(com.eight.journal.R.string.exit_datetime),
                value = formState.exitDateTime,
                onValueChange = { viewModel.updateExitDateTime(it) },
                required = false
            )

            // Exit Price
            TextField(
                value = formState.exitPrice,
                onValueChange = { viewModel.updateExitPrice(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.exit_price), style = EightTypography.bodyMedium) },
                singleLine = true,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                )
            )

            // Account Selector
            AccountSelector(
                accounts = accounts,
                selectedAccountId = formState.accountId,
                onAccountChange = { viewModel.updateAccountId(it) }
            )

            // Setup Type
            SetupTypeSelector(
                setupTags = activeSetupTags,
                currentSetupType = formState.setupType,
                onSetupTypeChange = { viewModel.updateSetupType(it) }
            )

            // Session
            TextField(
                value = formState.session,
                onValueChange = { viewModel.updateSession(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.session), style = EightTypography.bodyMedium) },
                singleLine = true
            )

            // Psychology Section
            SectionHeader(title = stringResource(com.eight.journal.R.string.psychology))

            // Entry Reason
            TextField(
                value = formState.entryReason,
                onValueChange = { viewModel.updateEntryReason(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.entry_reason), style = EightTypography.bodyMedium) },
                maxLines = 2,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    imeAction = androidx.compose.ui.text.input.ImeAction.Next
                )
            )

            // Exit Reason
            TextField(
                value = formState.exitReason,
                onValueChange = { viewModel.updateExitReason(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.exit_reason), style = EightTypography.bodyMedium) },
                maxLines = 2,
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(
                    imeAction = androidx.compose.ui.text.input.ImeAction.Next
                )
            )

            // Rule Adherence
            RuleAdherenceSelector(
                currentScore = formState.ruleAdherenceScore,
                onScoreChange = { viewModel.updateRuleAdherence(it) }
            )

            // Pre/Post Trade Mental State
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MentalStateSelector(
                    label = stringResource(com.eight.journal.R.string.pre_trade_mental),
                    currentState = formState.preTradeMentalState,
                    onStateChange = { viewModel.updatePreTradeMentalState(it) },
                    modifier = Modifier.weight(1f)
                )
                MentalStateSelector(
                    label = stringResource(com.eight.journal.R.string.post_trade_mental),
                    currentState = formState.postTradeMentalState,
                    onStateChange = { viewModel.updatePostTradeMentalState(it) },
                    modifier = Modifier.weight(1f)
                )
            }

            // Save Button
            Button(
                onClick = {
                    androidx.lifecycle.viewmodel.compose.viewModelScope.launch {
                        val result = viewModel.save()
                        when (result) {
                            is Result.Success -> onSave()
                            is Result.Failure -> { /* show error */ }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary
                )
            ) {
                Text(
                    text = if (tradeId > 0) stringResource(com.eight.journal.R.string.update) else stringResource(com.eight.journal.R.string.save),
                    style = EightTypography.labelLarge
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    val colors = EightColors()
    Text(
        text = title,
        style = EightTypography.titleSmall,
        color = colors.primary,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}

@Composable
fun DirectionSelector(
    selectedDirection: com.eight.journal.domain.model.TradeDirection,
    onDirectionChange: (com.eight.journal.domain.model.TradeDirection) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        com.eight.journal.domain.model.TradeDirection.values().forEach { direction ->
            val isSelected = selectedDirection == direction
            val directionColor = if (direction == com.eight.journal.domain.model.TradeDirection.LONG)
                if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
            else
                if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor

            GlassCard(
                modifier = Modifier.weight(1f).height(56.dp).padding(8.dp),
                onClick = { onDirectionChange(direction) }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (direction == com.eight.journal.domain.model.TradeDirection.LONG) "📈 LONG" else "📉 SHORT",
                        style = EightTypography.labelLarge,
                        color = if (isSelected) directionColor else colors.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun DateTimeField(
    label: String,
    value: kotlinx.datetime.LocalDateTime?,
    onValueChange: (kotlinx.datetime.LocalDateTime?) -> Unit,
    required: Boolean = true
) {
    // Simplified - in real app would show date/time picker dialog
    val displayText = value?.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")) ?: ""
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().height(56.dp).padding(8.dp),
        onClick = { /* show date/time picker */ }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = label,
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant
                )
                Text(
                    text = if (displayText.isEmpty()) stringResource(com.eight.journal.R.string.select_datetime) else displayText,
                    style = EightTypography.bodyMedium,
                    color = if (displayText.isEmpty()) colors.onSurfaceVariant.copy(alpha = 0.5f) else colors.onSurface
                )
            }
            Icon(
                imageVector = androidx.compose.material.icons.filled.CalendarMonth,
                contentDescription = "",
                tint = colors.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AccountSelector(
    accounts: List<com.eight.journal.domain.model.Account>,
    selectedAccountId: Long,
    onAccountChange: (Long) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    if (accounts.isEmpty()) {
        GlassCard(
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(com.eight.journal.R.string.no_accounts),
                    style = EightTypography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
        }
        return
    }

    GlassCard(
        modifier = Modifier.fillMaxWidth().height(56.dp).padding(8.dp),
        onClick = { /* show account picker dialog */ }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = stringResource(com.eight.journal.R.string.account),
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant
                )
                val selectedAccount = accounts.find { it.id == selectedAccountId } ?: accounts.firstOrNull()
                Text(
                    text = selectedAccount?.name ?: stringResource(com.eight.journal.R.string.select_account),
                    style = EightTypography.bodyMedium,
                    color = if (selectedAccount != null) colors.onSurface else colors.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }
            Icon(
                imageVector = androidx.compose.material.icons.filled.ArrowDropDown,
                contentDescription = "",
                tint = colors.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SetupTypeSelector(
    setupTags: List<com.eight.journal.domain.model.SetupTag>,
    currentSetupType: String,
    onSetupTypeChange: (String) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().height(56.dp).padding(8.dp),
        onClick = { /* show setup type picker dialog */ }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = stringResource(com.eight.journal.R.string.setup_type),
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant
                )
                Text(
                    text = currentSetupType.ifBlank { stringResource(com.eight.journal.R.string.select_setup) },
                    style = EightTypography.bodyMedium,
                    color = if (currentSetupType.isNotBlank()) colors.onSurface else colors.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }
            Icon(
                imageVector = androidx.compose.material.icons.filled.ArrowDropDown,
                contentDescription = "",
                tint = colors.onSurfaceVariant
            )
        }
    }
}

@Composable
fun RuleAdherenceSelector(
    currentScore: com.eight.journal.domain.model.RuleAdherence?,
    onScoreChange: (com.eight.journal.domain.model.RuleAdherence?) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(com.eight.journal.R.string.rule_adherence),
                style = EightTypography.labelSmall,
                color = colors.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                com.eight.journal.domain.model.RuleAdherence.values().forEach { adherence ->
                    val isSelected = currentScore == adherence
                    GlassCard(
                        modifier = Modifier.weight(1f).height(48.dp).padding(4.dp),
                        onClick = { onScoreChange(adherence) }
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = adherence.name,
                                style = EightTypography.labelMedium,
                                color = if (isSelected) colors.primary else colors.onSurfaceVariant
                            )
                        }
                    }
                }
                // Clear option
                GlassCard(
                    modifier = Modifier.weight(1f).height(48.dp).padding(4.dp),
                    onClick = { onScoreChange(null) }
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "—",
                            style = EightTypography.labelMedium,
                            color = colors.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MentalStateSelector(
    label: String,
    currentState: com.eight.journal.domain.model.MentalState?,
    onStateChange: (com.eight.journal.domain.model.MentalState?) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = modifier.height(120.dp).padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = label,
                style = EightTypography.labelSmall,
                color = colors.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                com.eight.journal.domain.model.MentalState.values().forEach { state ->
                    val isSelected = currentState == state
                    val stateColor = when (state) {
                        com.eight.journal.domain.model.MentalState.VERY_NEGATIVE -> if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor
                        com.eight.journal.domain.model.MentalState.NEGATIVE -> if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor
                        com.eight.journal.domain.model.MentalState.NEUTRAL -> colors.onSurfaceVariant
                        com.eight.journal.domain.model.MentalState.POSITIVE -> if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
                        com.eight.journal.domain.model.MentalState.VERY_POSITIVE -> if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
                    }

                    GlassCard(
                        modifier = Modifier.weight(1f).height(40.dp).padding(2.dp),
                        onClick = { onStateChange(state) }
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = state.value.toString(),
                                style = EightTypography.labelMedium,
                                color = if (isSelected) stateColor else colors.onSurfaceVariant
                            )
                        }
                    }
                }
                // Clear option
                GlassCard(
                    modifier = Modifier.width(40.dp).height(40.dp).padding(2.dp),
                    onClick = { onStateChange(null) }
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "—",
                            style = EightTypography.labelMedium,
                            color = colors.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}