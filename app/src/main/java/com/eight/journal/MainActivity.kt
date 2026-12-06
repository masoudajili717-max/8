package com.eight.journal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.eight.journal.ui.analytics.AnalyticsScreen
import com.eight.journal.ui.analytics.AnalyticsViewModel
import com.eight.journal.ui.home.HomeScreen
import com.eight.journal.ui.home.HomeViewModel
import com.eight.journal.ui.navigation.NavRoutes
import com.eight.journal.ui.navigation.NavGraph
import com.eight.journal.ui.rules.RulesScreen
import com.eight.journal.ui.rules.RulesViewModel
import com.eight.journal.ui.settings.SettingsScreen
import com.eight.journal.ui.settings.SettingsViewModel
import com.eight.journal.ui.splash.SplashScreen
import com.eight.journal.ui.theme.EightTheme
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.trades.AddTradeScreen
import com.eight.journal.ui.trades.AddTradeViewModel
import com.eight.journal.ui.trades.QuickAddTradeScreen
import com.eight.journal.ui.trades.QuickAddTradeViewModel
import com.eight.journal.ui.trades.TradesScreen
import com.eight.journal.ui.trades.TradesViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EightTheme {
                Surface(
                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                    color = EightColors().background
                ) {
                    val navController = rememberNavController()
                    NavGraph.AppNavHost(navController)
                }
            }
        }
    }
}