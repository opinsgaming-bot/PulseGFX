package com.pulsegfx.app.core.designsystem.haptics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback

class PulseHaptics(private val feedback: HapticFeedback) {
    fun tap() {
        feedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }

    fun confirm() {
        feedback.performHapticFeedback(HapticFeedbackType.LongPress)
    }
}

@Composable
fun rememberPulseHaptics(): PulseHaptics {
    val feedback = LocalHapticFeedback.current
    return remember(feedback) { PulseHaptics(feedback) }
}
