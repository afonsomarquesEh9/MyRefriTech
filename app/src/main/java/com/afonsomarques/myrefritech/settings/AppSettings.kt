package com.afonsomarques.myrefritech.settings

import com.afonsomarques.myrefritech.ui.theme.ThemePreference

data class AppSettings(
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val isTextEnlarged: Boolean = false
)
