package com.pulsegfx.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.pulsegfx.app.core.designsystem.components.AnimatedGradientBackground
import com.pulsegfx.app.core.designsystem.theme.PulseGfxTheme
import com.pulsegfx.app.ui.navigation.PulseBottomNavBar
import com.pulsegfx.app.ui.navigation.PulseNavGraph
import com.pulsegfx.app.ui.screens.OnboardingScreen
import com.pulsegfx.app.ui.screens.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val prefs by settingsViewModel.uiPreferences.collectAsStateWithLifecycle()

            PulseGfxTheme(
                accentTheme = prefs.accentTheme,
                useDynamicColor = prefs.useDynamicColor,
                isLiteUi = prefs.isLiteUi
            ) {
                val navController = rememberNavController()
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRouteClass = backStackEntry?.destination?.route
                    ?.substringBefore("/")
                    ?.substringBefore("?")

                AnimatedGradientBackground {
                    if (!prefs.hasCompletedOnboarding) {
                        OnboardingScreen(
                            onFinish = { settingsViewModel.completeOnboarding() }
                        )
                    } else {
                        Scaffold(
                            containerColor = androidx.compose.ui.graphics.Color.Transparent,
                            bottomBar = {
                                PulseBottomNavBar(
                                    currentRouteClassName = currentRouteClass,
                                    onNavigate = { route ->
                                        navController.navigate(route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        ) { innerPadding ->
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .windowInsetsPadding(WindowInsets.statusBars)
                                    .padding(bottom = innerPadding.calculateBottomPadding())
                            ) {
                                PulseNavGraph(navController = navController)
                            }
                        }
                    }
                }
            }
        }
    }
}
