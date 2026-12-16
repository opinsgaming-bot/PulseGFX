package com.pulsegfx.app.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pulsegfx.app.core.designsystem.theme.CardBorderSubtle
import com.pulsegfx.app.core.designsystem.theme.CardSurface
import com.pulsegfx.app.core.designsystem.theme.CardSurfaceElevated
import com.pulsegfx.app.core.designsystem.theme.PulseTheme

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 18.dp,
    highlightAccent: Boolean = false,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val uiConfig = PulseTheme.uiConfig
    val shape = RoundedCornerShape(cornerRadius)
    val borderColor = if (highlightAccent) {
        uiConfig.accentPrimary.copy(alpha = 0.45f)
    } else {
        CardBorderSubtle
    }

    val clickableModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }

    if (uiConfig.isLiteUi) {
        Surface(
            modifier = modifier
                .clip(shape)
                .then(clickableModifier),
            shape = shape,
            color = CardSurface,
            border = BorderStroke(1.dp, borderColor)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                content = content
            )
        }
    } else {
        val glassBrush = Brush.linearGradient(
            colors = listOf(
                CardSurfaceElevated.copy(alpha = 0.86f),
                CardSurface.copy(alpha = 0.72f),
                if (highlightAccent) {
                    uiConfig.accentPrimary.copy(alpha = 0.08f)
                } else {
                    Color.Transparent
                }
            )
        )
        Surface(
            modifier = modifier
                .clip(shape)
                .then(clickableModifier),
            shape = shape,
            color = Color.Transparent,
            border = BorderStroke(1.dp, borderColor)
        ) {
            Box(
                modifier = Modifier.background(glassBrush)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    content = content
                )
            }
        }
    }
}
