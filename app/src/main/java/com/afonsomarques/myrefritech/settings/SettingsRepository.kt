package com.afonsomarques.myrefritech.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.afonsomarques.myrefritech.ui.theme.ThemePreference
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private const val SETTINGS_DATASTORE_NAME = "myrefritech_settings"

private val Context.settingsDataStore by preferencesDataStore(
    name = SETTINGS_DATASTORE_NAME
)

class SettingsRepository(
    private val context: Context
) {
    val settings: Flow<AppSettings> = context.settingsDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            AppSettings(
                themePreference = preferences[THEME_PREFERENCE_KEY]
                    ?.let { savedValue ->
                        ThemePreference.entries.firstOrNull {
                            it.name == savedValue
                        }
                    }
                    ?: ThemePreference.SYSTEM,
                isTextEnlarged = preferences[TEXT_ENLARGED_KEY] ?: false
            )
        }

    suspend fun setThemePreference(themePreference: ThemePreference) {
        context.settingsDataStore.edit { preferences ->
            preferences[THEME_PREFERENCE_KEY] = themePreference.name
        }
    }

    suspend fun setTextEnlarged(isTextEnlarged: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[TEXT_ENLARGED_KEY] = isTextEnlarged
        }
    }

    suspend fun restoreDefaults() {
        context.settingsDataStore.edit { preferences ->
            preferences.remove(THEME_PREFERENCE_KEY)
            preferences.remove(TEXT_ENLARGED_KEY)
        }
    }

    private companion object {
        val THEME_PREFERENCE_KEY = stringPreferencesKey("theme_preference")
        val TEXT_ENLARGED_KEY = booleanPreferencesKey("text_enlarged")
    }
}
