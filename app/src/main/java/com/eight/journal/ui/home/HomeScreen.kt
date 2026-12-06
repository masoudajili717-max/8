package com.eight.journal.ui.home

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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.em
import com.eight.journal.ui.components.AnimatedPnL
import com.eight.journal.ui.components.GlassCard
import com.eight.journal.ui.components.Glyph8Icon
import com.eight.journal.ui.components.StatCard
import com.eight.journal.ui.navigation.NavRoutes
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.GlassCardShape
import com.eight.journal.ui.theme.isDarkTheme
import kotlinx.coroutines.flow.combine

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onNavigateToTrades: () -> Unit,
    onNavigateToAnalytics: () -> Unit,
    onNavigateToRules: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAddTrade: () -> Unit,
    onNavigateToQuickAdd: () -> Unit
) {
    val stats by viewModel.stats.collectAsStateWithLifecycle()
    val todaysPnl by viewModel.todaysPnl.collectAsStateWithLifecycle()
    val todaysWinRate by viewModel.todaysWinRate.collectAsStateWithLifecycle()
    val openTradesCount by viewModel.openTradesCount.collectAsStateWithLifecycle()
    val defaultAccountBalance by viewModel.defaultAccountBalance.collectAsStateWithLifecycle()
    val recentTrades by viewModel.recentTrades.collectAsStateWithLifecycle()

    val isDark = isDarkTheme()
    val colors = EightColors()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header with brand glyph
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = stringResource(com.eight.journal.R.string.app_name),
                    style = EightTypography.displaySmall,
                    color = colors.primary
                )
                Text(
                    text = stringResource(com.eight.journal.R.string.home_subtitle),
                    style = EightTypography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
            Glyph8Icon(
                modifier = Modifier.size(40.dp),
                color = colors.primary,
                animated = false
            )
        }

        // Main Stats Cards
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Row 1: Today's P&L and Win Rate
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(com.eight.journal.R.string.today_pnl),
                    value = "",
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onClick = onNavigateToTrades
                ) {
                    AnimatedPnL(value = todaysPnl, style = EightTypography.headlineMedium)
                }

                StatCard(
                    title = stringResource(com.eight.journal.R.string.win_rate),
                    value = "%,.1f%%".format(todaysWinRate),
                    icon = androidx.compose.material.icons.filled.TrendingUp,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onClick = onNavigateToAnalytics
                )
            }

            // Row 2: Open Trades and Account Balance
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(com.eight.journal.R.string.open_trades),
                    value = openTradesCount.toString(),
                    icon = androidx.compose.material.icons.filled.PendingActions,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onClick = onNavigateToTrades
                )

                StatCard(
                    title = stringResource(com.eight.journal.R.string.account_balance),
                    value = "\$%,.2f".format(defaultAccountBalance),
                    icon = androidx.compose.material.icons.filled.AccountBalanceWallet,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onClick = onNavigateToSettings
                )
            }

            // Overall Stats
            StatCard(
                title = stringResource(com.eight.journal.R.string.total_pnl),
                value = "\$%,.2f".format(stats.totalPnl),
                trend = if (stats.totalPnl != 0.0) (stats.totalPnl / Math.abs(stats.totalPnl)) * 100 else null,
                icon = androidx.compose.material.icons.filled.AttachMoney,
                modifier = Modifier.fillMaxWidth(),
                onClick = onNavigateToAnalytics
            )
        }

        // Quick Actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassCard(
                modifier = Modifier.weight(1f).fillMaxWidth().height(100.dp).padding(16.dp),
                onClick = onNavigateToAddTrade
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = stringResource(com.eight.journal.R.string.add_trade),
                            style = EightTypography.titleMedium,
                            color = colors.onSurface
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(com.eight.journal.R.string.add_trade_desc),
                            style = EightTypography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = androidx.compose.material.icons.filled.AddCircle,
                        contentDescription = "",
                        tint = colors.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            GlassCard(
                modifier = Modifier.weight(1f).fillMaxWidth().height(100.dp).padding(16.dp),
                onClick = onNavigateToQuickAdd
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = stringResource(com.eight.journal.R.string.quick_add),
                            style = EightTypography.titleMedium,
                            color = colors.onSurface
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(com.eight.journal.R.string.quick_add_desc),
                            style = EightTypography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = androidx.compose.material.icons.filled.FlashOn,
                        contentDescription = "",
                        tint = colors.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        // Recent Trades
        if (recentTrades.isNotEmpty()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(com.eight.journal.R.string.recent_trades),
                        style = EightTypography.titleMedium,
                        color = colors.onSurface
                    )
                    Text(
                        text = stringResource(com.eight.journal.R.string.view_all),
                        style = EightTypography.labelMedium,
                        color = colors.primary
                    ).let {
                        it.setOnClickListener { onNavigateToTrades() }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(recentTrades) { trade ->
                        TradeListItem(trade = trade, onClick = { /* navigate to detail */ })
                    }
                }
            }
        } else {
            // Empty state
            GlassCard(
                modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Glyph8Icon(
                        modifier = Modifier.size(48.dp),
                        color = colors.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(com.eight.journal.R.string.no_trades_yet),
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
        }
    }
}

@Composable
fun TradeListItem(
    trade: com.eight.journal.domain.model.Trade,
    onClick: () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = trade.symbol,
                    style = EightTypography.labelLarge,
                    color = colors.onSurface
                )
                Text(
                    text = "${trade.direction.name} • ${trade.entryDateTime.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, HH:mm"))}",
                    style = EightTypography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                trade.netPnl?.let { pnl ->
                    AnimatedPnL(value = pnl, style = EightTypography.labelLarge, showSign = true)
                }
                Text(
                    text = trade.result.name,
                    style = EightTypography.labelSmall,
                    color = when (trade.result) {
                        com.eight.journal.domain.model.TradeResult.WIN -> if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
                        com.eight.journal.domain.model.TradeResult.LOSS -> if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor
                        else -> colors.onSurfaceVariant
                    }
                )
            }
        }
    }
}