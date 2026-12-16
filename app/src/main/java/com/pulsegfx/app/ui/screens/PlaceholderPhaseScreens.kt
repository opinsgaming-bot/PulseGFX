package com.pulsegfx.app.ui.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pulsegfx.app.R
import com.pulsegfx.app.core.designsystem.components.GlassCard
import com.pulsegfx.app.core.designsystem.components.SkeletonBox
import com.pulsegfx.app.core.designsystem.theme.TextSecondary

@Composable
fun GamesScreen(modifier: Modifier = Modifier) {
    PhasePreviewScreen(
        titleRes = R.string.games_title,
        subtitleRes = R.string.games_subtitle,
        bodyRes = R.string.games_coming_phase3,
        modifier = modifier
    )
}

@Composable
fun BoosterScreen(modifier: Modifier = Modifier) {
    PhasePreviewScreen(
        titleRes = R.string.booster_title,
        subtitleRes = R.string.booster_subtitle,
        bodyRes = R.string.booster_coming_phase4,
        modifier = modifier
    )
}

@Composable
fun ProfilesScreen(modifier: Modifier = Modifier) {
    PhasePreviewScreen(
        titleRes = R.string.profiles_title,
        subtitleRes = R.string.profiles_subtitle,
        bodyRes = R.string.profiles_coming_phase5,
        modifier = modifier
    )
}

@Composable
private fun PhasePreviewScreen(
    @StringRes titleRes: Int,
    @StringRes subtitleRes: Int,
    @StringRes bodyRes: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(subtitleRes),
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        GlassCard(highlightAccent = true) {
            Text(
                text = stringResource(bodyRes),
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(14.dp))
            SkeletonBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            SkeletonBox(
                modifier = Modifier
                    .fillMaxWidth(0.72f)
                    .height(22.dp)
            )
        }
    }
}
