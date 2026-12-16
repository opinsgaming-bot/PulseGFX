package com.pulsegfx.app.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pulsegfx.app.core.designsystem.theme.CardSurface
import com.pulsegfx.app.core.designsystem.theme.CardSurfaceElevated
import com.pulsegfx.app.core.designsystem.theme.PulseTheme

@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 12.dp
) {
    val uiConfig = PulseTheme.uiConfig
    val shape = RoundedCornerShape(cornerRadius)

    if (uiConfig.reduceMotion) {
        Box(
            modifier = modifier
                .clip(shape)
                .background(CardSurfaceElevated)
        )
        return
    }

    val transition = rememberInfiniteTransition(label = "skeleton")
    val translate by transition.animateFloat(
        initialValue = -200f,
        targetValue = 600f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "skeleton_shift"
    )

    val brush = Brush.linearGradient(
        colors = listOf(CardSurface, CardSurfaceElevated, CardSurface),
        start = Offset(translate, 0f),
        end = Offset(translate + 240f, 120f)
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(brush)
    )
}
