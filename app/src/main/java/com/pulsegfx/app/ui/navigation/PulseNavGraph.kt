package com.pulsegfx.app.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.pulsegfx.app.core.designsystem.theme.PulseTheme
import com.pulsegfx.app.ui.screens.BoosterScreen
import com.pulsegfx.app.ui.screens.DashboardScreen
import com.pulsegfx.app.ui.screens.GamesScreen
import com.pulsegfx.app.ui.screens.ProfilesScreen
import com.pulsegfx.app.ui.screens.SettingsScreen

@Composable
fun PulseNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val reduceMotion = PulseTheme.uiConfig.reduceMotion

    NavHost(
        navController = navController,
        startDestination = PulseRoute.Dashboard,
        modifier = modifier,
        enterTransition = {
            if (reduceMotion) EnterTransition.None
            else fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 16 }
        },
        exitTransition = {
            if (reduceMotion) ExitTransition.None
            else fadeOut(tween(180)) + slideOutHorizontally(tween(180)) { -it / 16 }
        },
        popEnterTransition = {
            if (reduceMotion) EnterTransition.None
            else fadeIn(tween(220)) + slideInHorizontally(tween(220)) { -it / 16 }
        },
        popExitTransition = {
            if (reduceMotion) ExitTransition.None
            else fadeOut(tween(180)) + slideOutHorizontally(tween(180)) { it / 16 }
        }
    ) {
        composable<PulseRoute.Dashboard> {
            DashboardScreen(
                onOpenGames = {
                    navController.navigate(PulseRoute.Games) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable<PulseRoute.Games> { GamesScreen() }
        composable<PulseRoute.Booster> { BoosterScreen() }
        composable<PulseRoute.Profiles> { ProfilesScreen() }
        composable<PulseRoute.Settings> { SettingsScreen() }
    }
}
