package com.pulsegfx.app.ui.screens

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pulsegfx.app.core.datastore.UserPreferencesDataStore
import com.pulsegfx.app.core.model.AccentTheme
import com.pulsegfx.app.core.model.AppLanguage
import com.pulsegfx.app.core.model.UiPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefsDataStore: UserPreferencesDataStore
) : ViewModel() {

    val uiPreferences: StateFlow<UiPreferences> = prefsDataStore.uiPreferences
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UiPreferences()
        )

    fun selectAccentTheme(theme: AccentTheme) {
        viewModelScope.launch {
            prefsDataStore.setAccentTheme(theme)
        }
    }

    fun toggleDynamicColor(enabled: Boolean) {
        viewModelScope.launch {
            prefsDataStore.setUseDynamicColor(enabled)
        }
    }

    fun toggleLiteUi(enabled: Boolean) {
        viewModelScope.launch {
            prefsDataStore.setLiteUi(enabled)
        }
    }

    fun selectLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsDataStore.setLanguage(language)
            val locales = LocaleListCompat.forLanguageTags(language.tag)
            AppCompatDelegate.setApplicationLocales(locales)
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            prefsDataStore.setOnboardingCompleted(true)
        }
    }
}
