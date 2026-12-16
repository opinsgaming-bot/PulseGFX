package com.pulsegfx.app.core.model

enum class AccentTheme(val key: String) {
    CYBER_CYAN("cyber_cyan"),
    CRIMSON_BLAZE("crimson_blaze"),
    VENOM_GREEN("venom_green"),
    SOLAR_GOLD("solar_gold");

    companion object {
        fun fromKey(key: String?): AccentTheme =
            entries.firstOrNull { it.key == key } ?: CYBER_CYAN
    }
}

enum class AppLanguage(val tag: String) {
    ENGLISH("en"),
    HINDI("hi"),
    HINGLISH("hi-Latn");

    companion object {
        fun fromTag(tag: String?): AppLanguage =
            entries.firstOrNull { it.tag == tag } ?: ENGLISH
    }
}

data class UiPreferences(
    val accentTheme: AccentTheme = AccentTheme.CYBER_CYAN,
    val useDynamicColor: Boolean = false,
    val isLiteUi: Boolean = false,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val hasCompletedOnboarding: Boolean = false
)
