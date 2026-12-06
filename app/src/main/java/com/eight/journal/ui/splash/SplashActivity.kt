package com.eight.journal.ui.splash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.eight.journal.ui.theme.EightTheme
import com.eight.journal.ui.theme.EightColors
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EightTheme {
                Surface(
                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                    color = EightColors().background
                ) {
                    SplashScreen(onNavigateToHome = {
                        startActivity(android.content.Intent(this, MainActivity::class.java))
                        finish()
                    })
                }
            }
        }
    }
}