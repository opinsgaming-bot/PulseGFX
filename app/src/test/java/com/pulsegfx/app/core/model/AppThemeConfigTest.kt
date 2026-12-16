package com.pulsegfx.app.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class AppThemeConfigTest {

    @Test
    fun `AccentTheme fromKey returns matching theme and falls back to CYBER_CYAN`() {
        assertEquals(AccentTheme.CRIMSON_BLAZE, AccentTheme.fromKey("crimson_blaze"))
        assertEquals(AccentTheme.VENOM_GREEN, AccentTheme.fromKey("venom_green"))
        assertEquals(AccentTheme.SOLAR_GOLD, AccentTheme.fromKey("solar_gold"))
        assertEquals(AccentTheme.CYBER_CYAN, AccentTheme.fromKey("unknown_key"))
        assertEquals(AccentTheme.CYBER_CYAN, AccentTheme.fromKey(null))
    }

    @Test
    fun `AppLanguage fromTag returns matching language and falls back to ENGLISH`() {
        assertEquals(AppLanguage.HINDI, AppLanguage.fromTag("hi"))
        assertEquals(AppLanguage.HINGLISH, AppLanguage.fromTag("hi-Latn"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag("en"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag("fr"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag(null))
    }
}
