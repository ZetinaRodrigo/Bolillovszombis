package com.example.integradora.data

import android.content.Context
import androidx.core.content.edit

/**
 * Objeto encargado de gestionar la preferencia del tema (oscuro/claro)
 * utilizando SharedPreferences para persistir la selección del usuario.
 */
object ThemePreferences {

    private const val PREFS_NAME = "app_theme_prefs"
    private const val KEY_DARK_THEME = "dark_theme"

    /**
     * Lee la preferencia de modo oscuro guardada.
     * Si no existe un valor previo, devuelve 'true' (tema oscuro por defecto).
     */
    fun readDarkTheme(context: Context): Boolean {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.getBoolean(KEY_DARK_THEME, true)
    }

    /**
     * Guarda la preferencia del tema de forma asíncrona mediante apply().
     */
    fun saveDarkTheme(context: Context, isDark: Boolean) {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit {
            putBoolean(KEY_DARK_THEME, isDark)
        }
    }
}
