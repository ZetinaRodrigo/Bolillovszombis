package com.example.integradora.data

import android.content.Context
import androidx.core.content.edit

object ThemePreferences {

    private const val PREFS_NAME = "app_theme_prefs"
    private const val KEY_DARK_THEME = "dark_theme"

    fun readDarkTheme(context: Context): Boolean {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.getBoolean(KEY_DARK_THEME, true)
    }

    fun saveDarkTheme(context: Context, isDark: Boolean) {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit {
            putBoolean(KEY_DARK_THEME, isDark)
        }
    }
}
