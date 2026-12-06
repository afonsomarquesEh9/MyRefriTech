package com.afonsomarques.myrefritech.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.afonsomarques.myrefritech.ui.theme.ThemePreference
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {
    val settings: StateFlow<AppSettings> = repository.settings.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppSettings()
    )

    fun setThemePreference(themePreference: ThemePreference) {
        viewModelScope.launch {
            repository.setThemePreference(themePreference)
        }
    }

    fun setTextEnlarged(isTextEnlarged: Boolean) {
        viewModelScope.launch {
            repository.setTextEnlarged(isTextEnlarged)
        }
    }

    fun restoreDefaults() {
        viewModelScope.launch {
            repository.restoreDefaults()
        }
    }
}

class SettingsViewModelFactory(
    context: Context
) : ViewModelProvider.Factory {
    private val repository = SettingsRepository(context.applicationContext)

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            return SettingsViewModel(repository) as T
        }
        throw IllegalArgumentException("Classe ViewModel desconhecida: $modelClass")
    }
}
