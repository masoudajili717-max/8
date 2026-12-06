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
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
fun QuickAddTradeScreen(
    modifier: Modifier = Modifier,
    viewModel: QuickAddTradeViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    val formState by viewModel.formState.collectAsStateWithLifecycle()
    val accounts by viewModel.accounts.collectAsStateWithLifecycle()

    val isDark = isDarkTheme()
    val colors = EightColors()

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
                text = stringResource(com.eight.journal.R.string.quick_add),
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

        // Subtitle
        Text(
            text = stringResource(com.eight.journal.R.string.quick_add_desc),
            style = EightTypography.bodyMedium,
            color = colors.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth()
        )

        // Form - 5 critical fields
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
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

            // Account (optional but quick)
            if (accounts.isNotEmpty()) {
                QuickAccountSelector(
                    accounts = accounts,
                    selectedAccountId = formState.accountId,
                    onAccountChange = { viewModel.updateAccountId(it) }
                )
            }

            // Session (optional)
            TextField(
                value = formState.session,
                onValueChange = { viewModel.updateSession(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(text = stringResource(com.eight.journal.R.string.session), style = EightTypography.bodyMedium) },
                singleLine = true
            )

            // Save Button - prominent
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
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp).height(56.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary
                )
            ) {
                Text(
                    text = stringResource(com.eight.journal.R.string.log_trade_now),
                    style = EightTypography.titleMedium
                )
            }

            // Hint
            Text(
                text = stringResource(com.eight.journal.R.string.fill_later),
                style = EightTypography.bodySmall,
                color = colors.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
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
fun QuickAccountSelector(
    accounts: List<com.eight.journal.domain.model.Account>,
    selectedAccountId: Long,
    onAccountChange: (Long) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().height(56.dp).padding(8.dp),
        onClick = { /* show account picker */ }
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