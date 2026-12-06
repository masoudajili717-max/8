package com.eight.journal.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.eight.journal.ui.analytics.AnalyticsScreen
import com.eight.journal.ui.home.HomeScreen
import com.eight.journal.ui.rules.RulesScreen
import com.eight.journal.ui.settings.SettingsScreen
import com.eight.journal.ui.splash.SplashScreen
import com.eight.journal.ui.trades.AddTradeScreen
import com.eight.journal.ui.trades.QuickAddTradeScreen
import com.eight.journal.ui.trades.TradesScreen
import javax.inject.Inject

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: String = NavRoutes.SPLASH
) {
    NavHost(navController, startDestination) {
        composable(NavRoutes.SPLASH) {
            SplashScreen(onNavigateToHome = { navController.navigate(NavRoutes.HOME) { popUpTo(NavRoutes.SPLASH) { inclusive = true } } })
        }

        composable(NavRoutes.HOME) {
            HomeScreen(
                onNavigateToTrades = { navController.navigate(NavRoutes.TRADES) },
                onNavigateToAnalytics = { navController.navigate(NavRoutes.ANALYTICS) },
                onNavigateToRules = { navController.navigate(NavRoutes.RULES) },
                onNavigateToSettings = { navController.navigate(NavRoutes.SETTINGS) },
                onNavigateToAddTrade = { navController.navigate(NavRoutes.ADD_TRADE) },
                onNavigateToQuickAdd = { navController.navigate(NavRoutes.QUICK_ADD_TRADE) }
            )
        }

        composable(NavRoutes.TRADES) {
            TradesScreen(
                onNavigateToAddTrade = { navController.navigate(NavRoutes.ADD_TRADE) },
                onNavigateToQuickAdd = { navController.navigate(NavRoutes.QUICK_ADD_TRADE) },
                onNavigateToEdit = { tradeId -> navController.navigate(NavRoutes.EDIT_TRADE.replace("{tradeId}", tradeId.toString())) },
                onNavigateToDetail = { tradeId -> navController.navigate(NavRoutes.TRADE_DETAIL.replace("{tradeId}", tradeId.toString())) }
            )
        }

        composable(
            route = NavRoutes.ADD_TRADE,
            arguments = listOf()
        ) {
            AddTradeScreen(
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.QUICK_ADD_TRADE,
            arguments = listOf()
        ) {
            QuickAddTradeScreen(
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.EDIT_TRADE,
            arguments = listOf(androidx.navigation.navArgument("tradeId") { type = androidx.navigation.NavType.LongType })
        ) { backStackEntry ->
            val tradeId = backStackEntry.getLong("tradeId")
            AddTradeScreen(
                tradeId = tradeId,
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.TRADE_DETAIL,
            arguments = listOf(androidx.navigation.navArgument("tradeId") { type = androidx.navigation.NavType.LongType })
        ) { backStackEntry ->
            val tradeId = backStackEntry.getLong("tradeId")
            // TradeDetailScreen(tradeId = tradeId, onClose = { navController.popBackStack() })
            // For now, navigate back
            navController.popBackStack()
        }

        composable(NavRoutes.ANALYTICS) {
            AnalyticsScreen(
                onNavigateToTrades = { navController.navigate(NavRoutes.TRADES) }
            )
        }

        composable(NavRoutes.RULES) {
            RulesScreen(
                onNavigateToAddRule = { navController.navigate(NavRoutes.ADD_RULE) },
                onNavigateToEditRule = { ruleId -> navController.navigate(NavRoutes.EDIT_RULE.replace("{ruleId}", ruleId.toString())) }
            )
        }

        composable(NavRoutes.ADD_RULE) {
            // RuleEditorScreen(onSave = { navController.popBackStack() }, onCancel = { navController.popBackStack() })
            navController.popBackStack()
        }

        composable(
            route = NavRoutes.EDIT_RULE,
            arguments = listOf(androidx.navigation.navArgument("ruleId") { type = androidx.navigation.NavType.LongType })
        ) { backStackEntry ->
            val ruleId = backStackEntry.getLong("ruleId")
            // RuleEditorScreen(ruleId = ruleId, onSave = { navController.popBackStack() }, onCancel = { navController.popBackStack() })
            navController.popBackStack()
        }

        composable(NavRoutes.SETTINGS) {
            SettingsScreen(
                onNavigateToLanguage = { navController.navigate(NavRoutes.LANGUAGE_SELECTOR) },
                onNavigateToTheme = { navController.navigate(NavRoutes.THEME_SELECTOR) },
                onNavigateToBiometric = { navController.navigate(NavRoutes.BIOMETRIC_SETUP) },
                onNavigateToExport = { navController.navigate(NavRoutes.EXPORT_DATA) }
            )
        }

        composable(NavRoutes.LANGUAGE_SELECTOR) {
            // LanguageSelectorScreen(onClose = { navController.popBackStack() })
            navController.popBackStack()
        }

        composable(NavRoutes.THEME_SELECTOR) {
            // ThemeSelectorScreen(onClose = { navController.popBackStack() })
            navController.popBackStack()
        }

        composable(NavRoutes.BIOMETRIC_SETUP) {
            // BiometricSetupScreen(onClose = { navController.popBackStack() })
            navController.popBackStack()
        }

        composable(NavRoutes.EXPORT_DATA) {
            // ExportDataScreen(onClose = { navController.popBackStack() })
            navController.popBackStack()
        }
    }
}

@Composable
fun RememberNavController(): NavHostController = rememberNavController()