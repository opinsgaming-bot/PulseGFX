package com.pulsegfx.app.ui.screens

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pulsegfx.app.R
import com.pulsegfx.app.core.designsystem.components.GlassCard
import com.pulsegfx.app.core.designsystem.haptics.rememberPulseHaptics
import com.pulsegfx.app.core.designsystem.theme.CrimsonPrimary
import com.pulsegfx.app.core.designsystem.theme.CyanPrimary
import com.pulsegfx.app.core.designsystem.theme.GoldPrimary
import com.pulsegfx.app.core.designsystem.theme.StatusSuccess
import com.pulsegfx.app.core.designsystem.theme.TextSecondary
import com.pulsegfx.app.core.designsystem.theme.VenomPrimary
import com.pulsegfx.app.core.model.AccentTheme
import com.pulsegfx.app.core.model.AppLanguage

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val prefs by viewModel.uiPreferences.collectAsStateWithLifecycle()
    val haptics = rememberPulseHaptics()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = stringResource(R.string.settings_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        GlassCard {
            Text(
                text = stringResource(R.string.settings_accent_theme),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AccentOption(
                    color = CyanPrimary,
                    label = stringResource(R.string.theme_cyber_cyan),
                    selected = prefs.accentTheme == AccentTheme.CYBER_CYAN && !prefs.useDynamicColor,
                    onClick = {
                        haptics.tap()
                        viewModel.selectAccentTheme(AccentTheme.CYBER_CYAN)
                    }
                )
                AccentOption(
                    color = CrimsonPrimary,
                    label = stringResource(R.string.theme_crimson_blaze),
                    selected = prefs.accentTheme == AccentTheme.CRIMSON_BLAZE && !prefs.useDynamicColor,
                    onClick = {
                        haptics.tap()
                        viewModel.selectAccentTheme(AccentTheme.CRIMSON_BLAZE)
                    }
                )
                AccentOption(
                    color = VenomPrimary,
                    label = stringResource(R.string.theme_venom_green),
                    selected = prefs.accentTheme == AccentTheme.VENOM_GREEN && !prefs.useDynamicColor,
                    onClick = {
                        haptics.tap()
                        viewModel.selectAccentTheme(AccentTheme.VENOM_GREEN)
                    }
                )
                AccentOption(
                    color = GoldPrimary,
                    label = stringResource(R.string.theme_solar_gold),
                    selected = prefs.accentTheme == AccentTheme.SOLAR_GOLD && !prefs.useDynamicColor,
                    onClick = {
                        haptics.tap()
                        viewModel.selectAccentTheme(AccentTheme.SOLAR_GOLD)
                    }
                )
            }
        }

        GlassCard {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                ToggleRow(
                    title = stringResource(R.string.settings_material_you),
                    subtitle = stringResource(R.string.settings_material_you_desc),
                    checked = prefs.useDynamicColor,
                    onCheckedChange = {
                        haptics.tap()
                        viewModel.toggleDynamicColor(it)
                    }
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            ToggleRow(
                title = stringResource(R.string.settings_lite_ui),
                subtitle = stringResource(R.string.settings_lite_ui_desc),
                checked = prefs.isLiteUi,
                onCheckedChange = {
                    haptics.tap()
                    viewModel.toggleLiteUi(it)
                }
            )
        }

        GlassCard {
            Text(
                text = stringResource(R.string.settings_language),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = prefs.language == AppLanguage.ENGLISH,
                    onClick = {
                        haptics.tap()
                        viewModel.selectLanguage(AppLanguage.ENGLISH)
                    },
                    label = { Text(stringResource(R.string.lang_english)) }
                )
                FilterChip(
                    selected = prefs.language == AppLanguage.HINDI,
                    onClick = {
                        haptics.tap()
                        viewModel.selectLanguage(AppLanguage.HINDI)
                    },
                    label = { Text(stringResource(R.string.lang_hindi)) }
                )
                FilterChip(
                    selected = prefs.language == AppLanguage.HINGLISH,
                    onClick = {
                        haptics.tap()
                        viewModel.selectLanguage(AppLanguage.HINGLISH)
                    },
                    label = { Text(stringResource(R.string.lang_hinglish)) }
                )
            }
        }

        GlassCard {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = null,
                    tint = StatusSuccess,
                    modifier = Modifier.size(22.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.disclaimer_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(R.string.disclaimer_body),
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
private fun AccentOption(
    color: Color,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick)
            .padding(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(color)
                .then(
                    if (selected) Modifier.border(2.5.dp, Color.White, CircleShape)
                    else Modifier
                )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) MaterialTheme.colorScheme.onBackground else TextSecondary
        )
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
