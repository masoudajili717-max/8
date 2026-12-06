package com.eight.journal.ui.rules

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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.eight.journal.ui.components.GlassCard
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.isDarkTheme

@Composable
fun RulesScreen(
    modifier: Modifier = Modifier,
    viewModel: RulesViewModel = androidx.hilt.navigation.compose.hiltViewModel(),
    onNavigateToAddRule: () -> Unit,
    onNavigateToEditRule: (Long) -> Unit
) {
    val rules by viewModel.rules.collectAsStateWithLifecycle()
    val allRules by viewModel.allRules.collectAsStateWithLifecycle()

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
                    text = stringResource(com.eight.journal.R.string.rules_title),
                    style = EightTypography.displaySmall,
                    color = colors.primary
                )
                Text(
                    text = stringResource(com.eight.journal.R.string.rules_subtitle, allRules.size),
                    style = EightTypography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
            GlassCard(
                modifier = Modifier.size(48.dp).padding(8.dp),
                onClick = onNavigateToAddRule
            ) {
                Icon(
                    imageVector = androidx.compose.material.icons.filled.Add,
                    contentDescription = stringResource(com.eight.journal.R.string.add_rule),
                    tint = colors.primary,
                    modifier = Modifier.size(24.dp).padding(12.dp)
                )
            }
        }

        // Rules List
        if (allRules.isEmpty()) {
            GlassCard(
                modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = androidx.compose.material.icons.filled.Rule,
                        contentDescription = "",
                        tint = colors.onSurfaceVariant.copy(alpha = 0.3f),
                        modifier = Modifier.size(64.dp)
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(com.eight.journal.R.string.no_rules_yet),
                        style = EightTypography.titleMedium,
                        color = colors.onSurfaceVariant
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(com.eight.journal.R.string.create_first_rule),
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
                items(allRules) { rule ->
                    RuleItem(
                        rule = rule,
                        onClick = { onNavigateToEditRule(rule.id) },
                        onToggle = { viewModel.toggleRule(rule) }
                    )
                }
            }
        }
    }
}

@Composable
fun RuleItem(
    rule: com.eight.journal.domain.model.Rule,
    onClick: () -> Unit,
    onToggle: () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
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
                    Checkbox(
                        checked = rule.isActive,
                        onCheckedChange = { onToggle() },
                        colors = androidx.compose.material3.CheckboxDefaults.colors(
                            checkedColor = colors.primary,
                            uncheckedColor = colors.onSurfaceVariant
                        )
                    )
                    Text(
                        text = rule.title,
                        style = EightTypography.titleMedium,
                        color = if (rule.isActive) colors.onSurface else colors.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                }
                rule.description?.let { desc ->
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = desc,
                        style = EightTypography.bodySmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 2,
                        overflow = androidx.compose.ui.text.TextOverflow.Ellipsis
                    )
                }
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = rule.category,
                        style = EightTypography.labelSmall,
                        color = colors.primary,
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                            .background(colors.primaryContainer)
                            .clip(com.eight.journal.ui.theme.GlassCardShape)
                    )
                    Text(
                        text = "Created: ${rule.createdAt.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy"))}",
                        style = EightTypography.labelSmall,
                        color = colors.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
            Icon(
                imageVector = androidx.compose.material.icons.filled.ChevronRight,
                contentDescription = "",
                tint = colors.onSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}