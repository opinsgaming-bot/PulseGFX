package com.pulsegfx.app.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.pulsegfx.app.core.designsystem.theme.AmoledBlack
import com.pulsegfx.app.core.designsystem.theme.PulseTheme

@Composable
fun AnimatedGradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val uiConfig = PulseTheme.uiConfig

    if (uiConfig.reduceMotion) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(AmoledBlack),
            content = content
        )
        return
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bg_glow")
    val shift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_shift"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(AmoledBlack)
            .drawBehind {
                val primaryCenter = Offset(
                    x = size.width * (0.15f + 0.35f * shift),
                    y = size.height * 0.12f
                )
                val secondaryCenter = Offset(
                    x = size.width * (0.85f - 0.30f * shift),
                    y = size.height * 0.45f
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            uiConfig.accentPrimary.copy(alpha = 0.14f),
                            Color.Transparent
                        ),
                        center = primaryCenter,
                        radius = size.width * 0.85f
                    )
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            uiConfig.accentSecondary.copy(alpha = 0.10f),
                            Color.Transparent
                        ),
                        center = secondaryCenter,
                        radius = size.width * 0.75f
                    )
                )
            },
        content = content
    )
}
