package com.pulsegfx.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pulsegfx.app.R
import com.pulsegfx.app.core.designsystem.components.FpsGauge
import com.pulsegfx.app.core.designsystem.components.GlassCard
import com.pulsegfx.app.core.designsystem.components.PulseButton
import com.pulsegfx.app.core.designsystem.haptics.rememberPulseHaptics
import com.pulsegfx.app.core.designsystem.theme.PulseTheme
import com.pulsegfx.app.core.designsystem.theme.StatusWarning
import com.pulsegfx.app.core.designsystem.theme.TextSecondary

@Composable
fun DashboardScreen(
    onOpenGames: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = rememberPulseHaptics()
    val uiConfig = PulseTheme.uiConfig
    var selectedFps by remember { mutableIntStateOf(90) }
    val fpsOptions = listOf(60, 90, 120, 144)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text(
                text = stringResource(R.string.dashboard_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.dashboard_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        GlassCard(highlightAccent = true) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FpsGauge(
                    targetFps = selectedFps,
                    label = stringResource(R.string.fps_target_label),
                    size = 148.dp
                )
                Column(
                    modifier = Modifier.padding(start = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    fpsOptions.chunked(2).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            row.forEach { fps ->
                                FilterChip(
                                    selected = selectedFps == fps,
                                    onClick = {
                                        haptics.tap()
                                        selectedFps = fps
                                    },
                                    label = { Text("${fps}Hz") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = uiConfig.accentPrimary.copy(alpha = 0.2f),
                                        selectedLabelColor = uiConfig.accentPrimary
                                    )
                                )
                            }
                        }
                    }
                    PulseButton(
                        text = stringResource(R.string.nav_games),
                        icon = Icons.Rounded.Bolt,
                        onClick = onOpenGames,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        GlassCard {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = null,
                    tint = StatusWarning,
                    modifier = Modifier.size(24.dp)
                )
                Column {
                    Text(
                        text = stringResource(R.string.shizuku_status_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.shizuku_pending),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }

        Text(
            text = stringResource(R.string.quick_actions_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickActionTile(
                title = stringResource(R.string.action_boost_ram),
                icon = Icons.Rounded.Bolt,
                modifier = Modifier.weight(1f)
            )
            QuickActionTile(
                title = stringResource(R.string.action_device_info),
                icon = Icons.Rounded.Memory,
                modifier = Modifier.weight(1f)
            )
            QuickActionTile(
                title = stringResource(R.string.action_restore_default),
                icon = Icons.Rounded.Restore,
                modifier = Modifier.weight(1f)
            )
        }

        GlassCard {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = uiConfig.accentPrimary,
                    modifier = Modifier.size(24.dp)
                )
                Column {
                    Text(
                        text = stringResource(R.string.recommended_tier_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.recommended_tier_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    val uiConfig = PulseTheme.uiConfig
    val haptics = rememberPulseHaptics()
    GlassCard(
        modifier = modifier,
        cornerRadius = 14.dp,
        onClick = { haptics.tap() }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = uiConfig.accentPrimary,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1
            )
        }
    }
}
