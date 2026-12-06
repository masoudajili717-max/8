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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.em
import com.eight.journal.ui.components.AnimatedPnL
import com.eight.journal.ui.components.GlassCard
import com.eight.journal.ui.components.Glyph8Icon
import com.eight.journal.ui.navigation.NavRoutes
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.isDarkTheme
import kotlinx.coroutines.flow.combine

@Composable
fun TradesScreen(
    modifier: Modifier = Modifier,
    viewModel: TradesViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onNavigateToAddTrade: () -> Unit,
    onNavigateToQuickAdd: () -> Unit,
    onNavigateToEdit: (Long) -> Unit,
    onNavigateToDetail: (Long) -> Unit
) {
    val trades by viewModel.filteredTrades.collectAsStateWithLifecycle()
    val filter by viewModel.filter.collectAsStateWithLifecycle()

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
            Column {
                Text(
                    text = stringResource(com.eight.journal.R.string.trades_title),
                    style = EightTypography.displaySmall,
                    color = colors.primary
                )
                Text(
                    text = stringResource(com.eight.journal.R.string.trades_subtitle, trades.size),
                    style = EightTypography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GlassCard(
                    modifier = Modifier.size(48.dp).padding(8.dp),
                    onClick = onNavigateToQuickAdd
                ) {
                    Icon(
                        imageVector = androidx.compose.material.icons.filled.FlashOn,
                        contentDescription = stringResource(com.eight.journal.R.string.quick_add),
                        tint = colors.primary,
                        modifier = Modifier.size(24.dp).padding(12.dp)
                    )
                }
                GlassCard(
                    modifier = Modifier.size(48.dp).padding(8.dp),
                    onClick = onNavigateToAddTrade
                ) {
                    Icon(
                        imageVector = androidx.compose.material.icons.filled.Add,
                        contentDescription = stringResource(com.eight.journal.R.string.add_trade),
                        tint = colors.primary,
                        modifier = Modifier.size(24.dp).padding(12.dp)
                    )
                }
            }
        }

        // Filter Bar
        GlassCard(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 0.dp),
            elevation = 0f
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Search field
                TextField(
                    value = filter.symbol ?: "",
                    onValueChange = { viewModel.updateSymbol(it) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = stringResource(com.eight.journal.R.string.search_symbol), style = EightTypography.bodyMedium, color = colors.onSurfaceVariant) },
                    leadingIcon = { Icon(imageVector = androidx.compose.material.icons.filled.Search, contentDescription = "", tint = colors.onSurfaceVariant) },
                    trailingIcon = {
                        if (filter.symbol?.isNotBlank() == true) {
                            IconButton(onClick = { viewModel.updateSymbol("") }) {
                                Icon(imageVector = androidx.compose.material.icons.filled.Close, contentDescription = "", tint = colors.onSurfaceVariant)
                            }
                        }
                    },
                    colors = androidx.compose.material3.TextFieldDefaults.textFieldColors(
                        containerColor = colors.surfaceContainerHighest,
                        unfocusedContainerColor = colors.surfaceContainerHighest
                    )
                )

                // Filter chips row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        label = stringResource(com.eight.journal.R.string.filter_result),
                        selected = filter.result != null,
                        onClick = { /* show result filter dialog */ }
                    )
                    FilterChip(
                        label = stringResource(com.eight.journal.R.string.filter_session),
                        selected = filter.session?.isNotBlank() == true,
                        onClick = { /* show session filter dialog */ }
                    )
                    FilterChip(
                        label = stringResource(com.eight.journal.R.string.filter_setup),
                        selected = filter.setupType?.isNotBlank() == true,
                        onClick = { /* show setup filter dialog */ }
                    )
                    if (filter.symbol?.isNotBlank() == true || filter.result != null || filter.session?.isNotBlank() == true || filter.setupType?.isNotBlank() == true) {
                        FilterChip(
                            label = stringResource(com.eight.journal.R.string.clear_filters),
                            selected = false,
                            onClick = { viewModel.clearFilters() },
                            isAction = true
                        )
                    }
                }
            }
        }

        // Trades List
        if (trades.isEmpty()) {
            GlassCard(
                modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Glyph8Icon(
                        modifier = Modifier.size(64.dp),
                        color = colors.onSurfaceVariant.copy(alpha = 0.3f)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (filter.symbol?.isNotBlank() == true || filter.result != null || filter.session?.isNotBlank() == true || filter.setupType?.isNotBlank() == true)
                            stringResource(com.eight.journal.R.string.no_matching_trades)
                        else
                            stringResource(com.eight.journal.R.string.no_trades_yet),
                        style = EightTypography.titleMedium,
                        color = colors.onSurfaceVariant
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(com.eight.journal.R.string.start_logging),
                        style = EightTypography.bodyMedium,
                        color = colors.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
            ) {
                items(trades) { trade ->
                    TradeListItem(
                        trade = trade,
                        onClick = { onNavigateToDetail(trade.id) },
                        onLongClick = { onNavigateToEdit(trade.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun TradeListItem(
    trade: com.eight.journal.domain.model.Trade,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .padding(horizontal = 0.dp, vertical = 0.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = trade.symbol,
                        style = EightTypography.titleMedium,
                        color = colors.onSurface
                    )
                    TradeDirectionBadge(direction = trade.direction)
                    TradeResultBadge(result = trade.result)
                }
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${trade.entryDateTime.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"))} • ${trade.session ?: stringResource(com.eight.journal.R.string.unknown_session)}",
                    style = EightTypography.bodySmall,
                    color = colors.onSurfaceVariant
                )
                trade.setupType?.let { setup ->
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = setup,
                        style = EightTypography.labelSmall,
                        color = colors.primary
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                trade.netPnl?.let { pnl ->
                    AnimatedPnL(value = pnl, style = EightTypography.titleMedium, showSign = true)
                }
                Text(
                    text = "R: %,.2f".format(trade.rMultiple ?: 0.0),
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun TradeDirectionBadge(direction: com.eight.journal.domain.model.TradeDirection) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Box(
        modifier = Modifier
            .padding(horizontal = 6.dp, vertical = 2.dp)
            .background(if (direction == com.eight.journal.domain.model.TradeDirection.LONG)
                (if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor).copy(alpha = 0.2f)
            else
                (if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor).copy(alpha = 0.2f))
            .clip(com.eight.journal.ui.theme.GlassCardShape)
    ) {
        Text(
            text = if (direction == com.eight.journal.domain.model.TradeDirection.LONG) "LONG" else "SHORT",
            style = EightTypography.labelSmall,
            color = if (direction == com.eight.journal.domain.model.TradeDirection.LONG)
                if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
            else
                if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun TradeResultBadge(result: com.eight.journal.domain.model.TradeResult) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    val (label, color) = when (result) {
        com.eight.journal.domain.model.TradeResult.WIN -> "WIN" to (if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor)
        com.eight.journal.domain.model.TradeResult.LOSS -> "LOSS" to (if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor)
        com.eight.journal.domain.model.TradeResult.BREAKEVEN -> "BE" to colors.onSurfaceVariant
        com.eight.journal.domain.model.TradeResult.OPEN -> "OPEN" to colors.primary
    }

    Box(
        modifier = Modifier
            .padding(horizontal = 6.dp, vertical = 2.dp)
            .background(color.copy(alpha = 0.2f))
            .clip(com.eight.journal.ui.theme.GlassCardShape)
    ) {
        Text(
            text = label,
            style = EightTypography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun FilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    isAction: Boolean = false
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    val containerColor = if (selected) {
        if (isAction) colors.errorContainer else colors.primaryContainer
    } else {
        colors.surfaceContainerHighest
    }
    val contentColor = if (selected) {
        if (isAction) colors.onErrorContainer else colors.onPrimaryContainer
    } else {
        colors.onSurfaceVariant
    }

    androidx.compose.material3.FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(text = label, style = EightTypography.labelSmall, color = contentColor) },
        modifier = Modifier.height(32.dp),
        colors = androidx.compose.material3.FilterChipDefaults.filterChipColors(
            containerColor = containerColor,
            selectedContainerColor = containerColor
        )
    )
}