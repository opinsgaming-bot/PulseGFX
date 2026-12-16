package com.pulsegfx.app.core.designsystem.theme

import android.content.Context
import android.os.Build
import android.provider.Settings
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.pulsegfx.app.core.model.AccentTheme

@Immutable
data class PulseUiConfig(
    val isLiteUi: Boolean = false,
    val reduceMotion: Boolean = false,
    val accentPrimary: Color = CyanPrimary,
    val accentSecondary: Color = CyanSecondary
)

val LocalPulseUiConfig = staticCompositionLocalOf { PulseUiConfig() }

private fun accentColorScheme(accentTheme: AccentTheme): ColorScheme {
    val (primary, secondary, tertiary) = when (accentTheme) {
        AccentTheme.CYBER_CYAN -> Triple(CyanPrimary, CyanSecondary, CyanTertiary)
        AccentTheme.CRIMSON_BLAZE -> Triple(CrimsonPrimary, CrimsonSecondary, CrimsonTertiary)
        AccentTheme.VENOM_GREEN -> Triple(VenomPrimary, VenomSecondary, VenomTertiary)
        AccentTheme.SOLAR_GOLD -> Triple(GoldPrimary, GoldSecondary, GoldTertiary)
    }

    return darkColorScheme(
        primary = primary,
        onPrimary = AmoledBlack,
        secondary = secondary,
        onSecondary = AmoledBlack,
        tertiary = tertiary,
        background = AmoledBlack,
        onBackground = TextPrimary,
        surface = DeepObsidian,
        onSurface = TextPrimary,
        surfaceVariant = CardSurface,
        onSurfaceVariant = TextSecondary,
        surfaceContainer = CardSurface,
        surfaceContainerHigh = CardSurfaceElevated,
        outline = CardBorderSubtle,
        error = StatusError,
        onError = TextPrimary
    )
}

private fun Context.isSystemReduceMotionEnabled(): Boolean {
    return try {
        Settings.Global.getFloat(
            contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1.0f
        ) == 0f
    } catch (_: SecurityException) {
        false
    }
}

@Composable
fun PulseGfxTheme(
    accentTheme: AccentTheme = AccentTheme.CYBER_CYAN,
    useDynamicColor: Boolean = false,
    isLiteUi: Boolean = false,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val systemReduceMotion = remember(context) { context.isSystemReduceMotionEnabled() }
    val reduceMotion = isLiteUi || systemReduceMotion

    val colorScheme = if (useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        dynamicDarkColorScheme(context).copy(
            background = AmoledBlack,
            surface = DeepObsidian
        )
    } else {
        accentColorScheme(accentTheme)
    }

    val uiConfig = PulseUiConfig(
        isLiteUi = isLiteUi,
        reduceMotion = reduceMotion,
        accentPrimary = colorScheme.primary,
        accentSecondary = colorScheme.secondary
    )

    CompositionLocalProvider(LocalPulseUiConfig provides uiConfig) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = PulseTypography,
            shapes = PulseShapes,
            content = content
        )
    }
}

object PulseTheme {
    val uiConfig: PulseUiConfig
        @Composable
        @ReadOnlyComposable
        get() = LocalPulseUiConfig.current
}
