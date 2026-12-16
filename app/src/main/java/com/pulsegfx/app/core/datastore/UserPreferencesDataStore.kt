package com.pulsegfx.app.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.pulsegfx.app.core.model.AccentTheme
import com.pulsegfx.app.core.model.AppLanguage
import com.pulsegfx.app.core.model.UiPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private object Keys {
        val ACCENT_THEME = stringPreferencesKey("accent_theme")
        val USE_DYNAMIC_COLOR = booleanPreferencesKey("use_dynamic_color")
        val IS_LITE_UI = booleanPreferencesKey("is_lite_ui")
        val APP_LANGUAGE = stringPreferencesKey("app_language")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
    }

    val uiPreferences: Flow<UiPreferences> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            UiPreferences(
                accentTheme = AccentTheme.fromKey(prefs[Keys.ACCENT_THEME]),
                useDynamicColor = prefs[Keys.USE_DYNAMIC_COLOR] ?: false,
                isLiteUi = prefs[Keys.IS_LITE_UI] ?: false,
                language = AppLanguage.fromTag(prefs[Keys.APP_LANGUAGE]),
                hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: false
            )
        }

    suspend fun setAccentTheme(theme: AccentTheme) {
        dataStore.edit { it[Keys.ACCENT_THEME] = theme.key }
    }

    suspend fun setUseDynamicColor(enabled: Boolean) {
        dataStore.edit { it[Keys.USE_DYNAMIC_COLOR] = enabled }
    }

    suspend fun setLiteUi(enabled: Boolean) {
        dataStore.edit { it[Keys.IS_LITE_UI] = enabled }
    }

    suspend fun setLanguage(language: AppLanguage) {
        dataStore.edit { it[Keys.APP_LANGUAGE] = language.tag }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.edit { it[Keys.ONBOARDING_DONE] = completed }
    }
}
