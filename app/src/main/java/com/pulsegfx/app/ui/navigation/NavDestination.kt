package com.pulsegfx.app.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Games
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.ui.graphics.vector.ImageVector
import com.pulsegfx.app.R
import kotlinx.serialization.Serializable

sealed interface PulseRoute {
    @Serializable
    data object Dashboard : PulseRoute

    @Serializable
    data object Games : PulseRoute

    @Serializable
    data object Booster : PulseRoute

    @Serializable
    data object Profiles : PulseRoute

    @Serializable
    data object Settings : PulseRoute
}

data class TopLevelDestination(
    val route: PulseRoute,
    @StringRes val labelRes: Int,
    val icon: ImageVector
)

val topLevelDestinations = listOf(
    TopLevelDestination(PulseRoute.Dashboard, R.string.nav_dashboard, Icons.Rounded.Dashboard),
    TopLevelDestination(PulseRoute.Games, R.string.nav_games, Icons.Rounded.Games),
    TopLevelDestination(PulseRoute.Booster, R.string.nav_booster, Icons.Rounded.Bolt),
    TopLevelDestination(PulseRoute.Profiles, R.string.nav_profiles, Icons.Rounded.Tune),
    TopLevelDestination(PulseRoute.Settings, R.string.nav_settings, Icons.Rounded.Settings)
)
