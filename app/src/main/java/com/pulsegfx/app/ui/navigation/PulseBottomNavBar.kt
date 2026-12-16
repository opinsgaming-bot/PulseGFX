package com.pulsegfx.app.ui.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pulsegfx.app.core.designsystem.haptics.rememberPulseHaptics
import com.pulsegfx.app.core.designsystem.theme.CardBorderSubtle
import com.pulsegfx.app.core.designsystem.theme.CardSurface
import com.pulsegfx.app.core.designsystem.theme.PulseTheme
import com.pulsegfx.app.core.designsystem.theme.TextSecondary

@Composable
fun PulseBottomNavBar(
    currentRouteClassName: String?,
    onNavigate: (PulseRoute) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiConfig = PulseTheme.uiConfig
    val haptics = rememberPulseHaptics()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(CardSurface.copy(alpha = if (uiConfig.isLiteUi) 1f else 0.92f))
            .border(1.dp, CardBorderSubtle, RoundedCornerShape(22.dp))
            .padding(horizontal = 6.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        topLevelDestinations.forEach { destination ->
            val selected = currentRouteClassName == destination.route::class.qualifiedName
            val scale by animateFloatAsState(
                targetValue = if (selected && !uiConfig.reduceMotion) 1.08f else 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                ),
                label = "nav_scale"
            )
            val tint by animateColorAsState(
                targetValue = if (selected) uiConfig.accentPrimary else TextSecondary,
                label = "nav_tint"
            )
            val pillBg by animateColorAsState(
                targetValue = if (selected) uiConfig.accentPrimary.copy(alpha = 0.14f) else Color.Transparent,
                label = "nav_pill"
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(pillBg)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        if (!selected) {
                            haptics.tap()
                            onNavigate(destination.route)
                        }
                    }
                    .padding(vertical = 8.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = destination.icon,
                    contentDescription = stringResource(destination.labelRes),
                    tint = tint,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = stringResource(destination.labelRes),
                    color = tint,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}
