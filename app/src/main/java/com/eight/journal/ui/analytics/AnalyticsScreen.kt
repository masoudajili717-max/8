package com.eight.journal.ui.analytics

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
import androidx.compose.material3.Text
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
import com.eight.journal.ui.components.AnimatedPnL
import com.eight.journal.ui.components.GlassCard
import com.eight.journal.ui.components.StatCard
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.isDarkTheme
import kotlinx.coroutines.flow.combine

@Composable
fun AnalyticsScreen(
    modifier: Modifier = Modifier,
    viewModel: AnalyticsViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onNavigateToTrades: () -> Unit
) {
    val stats by viewModel.stats.collectAsStateWithLifecycle()
    val equityCurve by viewModel.equityCurve.collectAsStateWithLifecycle()
    val pnlByDay by viewModel.pnlByDay.collectAsStateWithLifecycle()
    val sessionBreakdown by viewModel.sessionBreakdown.collectAsStateWithLifecycle()
    val dayOfWeekBreakdown by viewModel.dayOfWeekBreakdown.collectAsStateWithLifecycle()
    val hourBreakdown by viewModel.hourBreakdown.collectAsStateWithLifecycle()
    val symbolBreakdown by viewModel.symbolBreakdown.collectAsStateWithLifecycle()
    val setupBreakdown by viewModel.setupBreakdown.collectAsStateWithLifecycle()
    val psychologyMirror by viewModel.psychologyMirror.collectAsStateWithLifecycle()

    val isDark = isDarkTheme()
    val colors = EightColors()

    androidx.compose.foundation.layout.Column(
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
                    text = stringResource(com.eight.journal.R.string.analytics_title),
                    style = EightTypography.displaySmall,
                    color = colors.primary
                )
                Text(
                    text = stringResource(com.eight.journal.R.string.analytics_subtitle),
                    style = EightTypography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
        }

        // Key Stats Row
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(com.eight.journal.R.string.total_pnl),
                    value = "\$%,.2f".format(stats.totalPnl),
                    icon = androidx.compose.material.icons.filled.AttachMoney,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
                StatCard(
                    title = stringResource(com.eight.journal.R.string.win_rate),
                    value = "%,.1f%%".format(stats.winRate),
                    icon = androidx.compose.material.icons.filled.TrendingUp,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(com.eight.journal.R.string.profit_factor),
                    value = if (stats.profitFactor.isInfinite()) "∞" else "%,.2f".format(stats.profitFactor),
                    icon = androidx.compose.material.icons.filled.Scale,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
                StatCard(
                    title = stringResource(com.eight.journal.R.string.avg_r),
                    value = "%,.2f".format(stats.avgRMultiple),
                    icon = androidx.compose.material.icons.filled.Straighten,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = stringResource(com.eight.journal.R.string.max_drawdown),
                    value = "\$%,.2f".format(stats.maxDrawdown),
                    icon = androidx.compose.material.icons.filled.ShowChart,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
                StatCard(
                    title = stringResource(com.eight.journal.R.string.expectancy),
                    value = "\$%,.2f".format(stats.expectancy),
                    icon = androidx.compose.material.icons.filled.Psychology,
                    modifier = Modifier.weight(1f).fillMaxWidth()
                )
            }
        }

        // Equity Curve (simplified chart)
        GlassCard(
            modifier = Modifier.fillMaxWidth().height(200.dp).padding(0.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(com.eight.journal.R.string.equity_curve),
                    style = EightTypography.titleMedium,
                    color = colors.onSurface
                )
                EquityCurveChart(
                    points = equityCurve,
                    modifier = Modifier.fillMaxWidth().height(140.dp)
                )
            }
        }

        // P&L Calendar
        GlassCard(
            modifier = Modifier.fillMaxWidth().height(200.dp).padding(0.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(com.eight.journal.R.string.pnl_calendar),
                    style = EightTypography.titleMedium,
                    color = colors.onSurface
                )
                PnlCalendarChart(
                    pnlByDay = pnlByDay,
                    modifier = Modifier.fillMaxWidth().height(140.dp)
                )
            }
        }

        // Psychology Mirror - Innovation Delta
        GlassCard(
            modifier = Modifier.fillMaxWidth().padding(0.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(com.eight.journal.R.string.psychology_mirror),
                        style = EightTypography.titleMedium,
                        color = colors.onSurface
                    )
                    Text(
                        text = stringResource(com.eight.journal.R.string.innovation_badge),
                        style = EightTypography.labelSmall,
                        color = colors.primary,
                        modifier = Modifier
                            .padding(8.dp, 4.dp)
                            .background(colors.primaryContainer)
                            .clip(com.eight.journal.ui.theme.GlassCardShape)
                    )
                }
                PsychologyMirrorChart(
                    data = psychologyMirror,
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )
            }
        }

        // Breakdowns
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                BreakdownSection(
                    title = stringResource(com.eight.journal.R.string.by_session),
                    data = sessionBreakdown.map { it.value }.sortedByDescending { it.totalPnl },
                    itemContent = { stat ->
                        BreakdownItem(
                            label = stat.session,
                            trades = stat.trades,
                            winRate = stat.winRate,
                            pnl = stat.totalPnl,
                            avgR = stat.avgR
                        )
                    }
                )
            }
            item {
                BreakdownSection(
                    title = stringResource(com.eight.journal.R.string.by_day_of_week),
                    data = dayOfWeekBreakdown.map { it.value }.sortedBy { it.day.ordinal },
                    itemContent = { stat ->
                        BreakdownItem(
                            label = stat.day.name,
                            trades = stat.trades,
                            winRate = stat.winRate,
                            pnl = stat.totalPnl
                        )
                    }
                )
            }
            item {
                BreakdownSection(
                    title = stringResource(com.eight.journal.R.string.by_hour),
                    data = hourBreakdown.map { it.value }.sortedBy { it.hour },
                    itemContent = { stat ->
                        BreakdownItem(
                            label = "%02d:00".format(stat.hour),
                            trades = stat.trades,
                            winRate = stat.winRate,
                            pnl = stat.totalPnl
                        )
                    }
                )
            }
            item {
                BreakdownSection(
                    title = stringResource(com.eight.journal.R.string.by_symbol),
                    data = symbolBreakdown.map { it.value }.sortedByDescending { it.totalPnl },
                    itemContent = { stat ->
                        BreakdownItem(
                            label = stat.symbol,
                            trades = stat.trades,
                            winRate = stat.winRate,
                            pnl = stat.totalPnl,
                            avgR = stat.avgR
                        )
                    }
                )
            }
            item {
                BreakdownSection(
                    title = stringResource(com.eight.journal.R.string.by_setup),
                    data = setupBreakdown.map { it.value }.sortedByDescending { it.totalPnl },
                    itemContent = { stat ->
                        BreakdownItem(
                            label = stat.setup,
                            trades = stat.trades,
                            winRate = stat.winRate,
                            pnl = stat.totalPnl,
                            avgR = stat.avgR
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun EquityCurveChart(
    points: List<com.eight.journal.ui.analytics.EquityPoint>,
    modifier: Modifier = Modifier
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    // Simplified line chart using Canvas
    androidx.compose.foundation.Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas

        val width = size.width
        val height = size.height
        val padding = 20f

        val balances = points.map { it.balance }
        val minBalance = balances.minOrNull() ?: 0f
        val maxBalance = balances.maxOrNull() ?: 1f
        val range = if (maxBalance == minBalance) 1f else maxBalance - minBalance

        val path = androidx.compose.ui.graphics.Path()
        points.forEachIndexed { index, point ->
            val x = padding + (index / (points.size - 1).toFloat()) * (width - 2 * padding)
            val y = height - padding - ((point.balance - minBalance) / range) * (height - 2 * padding)
            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        val profitColor = if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
        val lossColor = if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor

        drawPath(
            path = path,
            color = if ((points.last().balance - points.first().balance) >= 0) profitColor else lossColor,
            style = androidx.compose.ui.graphics.Paint.Style.Stroke,
            strokeWidth = 3f
        )

        // Fill area
        val fillPath = androidx.compose.ui.graphics.Path().apply {
            path.asIterable().forEach { segment ->
                this.addPath(path)
            }
            lineTo(width - padding, height - padding)
            lineTo(padding, height - padding)
            close()
        }
        drawPath(
            path = fillPath,
            color = (if ((points.last().balance - points.first().balance) >= 0) profitColor else lossColor).copy(alpha = 0.1f),
            style = androidx.compose.ui.graphics.Paint.Style.Fill
        )
    }
}

@Composable
fun PnlCalendarChart(
    pnlByDay: Map<kotlinx.datetime.LocalDate, Double>,
    modifier: Modifier = Modifier
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    // Simplified calendar heatmap
    androidx.compose.foundation.layout.Box(modifier = modifier) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Show last 30 days
            val today = kotlinx.datetime.LocalDate.now()
            (0..29).reversed().forEach { daysAgo ->
                val date = today.minusDays(daysAgo)
                val pnl = pnlByDay[date] ?: 0.0
                val intensity = when {
                    pnl > 0 -> 1f
                    pnl < 0 -> 1f
                    else -> 0.1f
                }
                val color = when {
                    pnl > 0 -> (if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor).copy(alpha = 0.3f + 0.7f * intensity)
                    pnl < 0 -> (if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor).copy(alpha = 0.3f + 0.7f * intensity)
                    else -> colors.surfaceContainerHighest
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .background(color)
                        .clip(com.eight.journal.ui.theme.GlassCardShape)
                )
            }
        }
    }
}

@Composable
fun PsychologyMirrorChart(
    data: Map<com.eight.journal.domain.model.MentalState, com.eight.journal.ui.analytics.PsychologyPoint>,
    modifier: Modifier = Modifier
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        com.eight.journal.domain.model.MentalState.values().reversed().forEach { state ->
            val point = data[state]
            val winRate = point?.winRate ?: 0.0
            val trades = point?.trades ?: 0
            val avgPnl = point?.avgPnl ?: 0.0

            val stateColor = when (state) {
                com.eight.journal.domain.model.MentalState.VERY_NEGATIVE -> if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor
                com.eight.journal.domain.model.MentalState.NEGATIVE -> if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor
                com.eight.journal.domain.model.MentalState.NEUTRAL -> colors.onSurfaceVariant
                com.eight.journal.domain.model.MentalState.POSITIVE -> if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
                com.eight.journal.domain.model.MentalState.VERY_POSITIVE -> if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
            }

            Row(
                modifier = Modifier.fillMaxWidth().height(32.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = state.name,
                    style = EightTypography.labelSmall,
                    color = stateColor,
                    modifier = Modifier.width(80.dp)
                )
                // Win rate bar
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(16.dp)
                        .background(colors.surfaceContainerHighest)
                        .clip(com.eight.journal.ui.theme.GlassCardShape)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width((winRate / 100).coerceIn(0f, 1f))
                            .background(stateColor.copy(alpha = 0.6f))
                            .clip(com.eight.journal.ui.theme.GlassCardShape)
                    )
                }
                Text(
                    text = "%,.0f%%".format(winRate),
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.width(50.dp)
                )
                Text(
                    text = "n=$trades",
                    style = EightTypography.labelSmall,
                    color = colors.onSurfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.width(40.dp)
                )
                AnimatedPnL(value = avgPnl, style = EightTypography.labelSmall, showSign = true, modifier = Modifier.width(80.dp))
            }
        }
    }
}

@Composable
fun BreakdownSection<T>(
    title: String,
    data: List<T>,
    itemContent: @Composable (T) -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier.fillMaxWidth().padding(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = EightTypography.titleMedium,
                color = colors.onSurface
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                data.forEach { item ->
                    itemContent(item)
                }
            }
        }
    }
}

@Composable
fun BreakdownItem(
    label: String,
    trades: Int,
    winRate: Double,
    pnl: Double,
    avgR: Double? = null
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = EightTypography.bodyMedium,
            color = colors.onSurface,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "%,.1f%%".format(winRate),
            style = EightTypography.labelMedium,
            color = if (winRate >= 50) (if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor) else colors.onSurfaceVariant,
            modifier = Modifier.width(60.dp)
        )
        AnimatedPnL(value = pnl, style = EightTypography.labelMedium, showSign = true, modifier = Modifier.width(100.dp))
        avgR?.let {
            Text(
                text = "R:%,.2f".format(it),
                style = EightTypography.labelSmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.width(60.dp)
            )
        }
        Text(
            text = "n=$trades",
            style = EightTypography.labelSmall,
            color = colors.onSurfaceVariant.copy(alpha = 0.7f),
            modifier = Modifier.width(40.dp)
        )
    }
}