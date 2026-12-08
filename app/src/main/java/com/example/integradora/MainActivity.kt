package com.example.integradora

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.integradora.data.ThemePreferences
import com.example.integradora.presentation.navigation.AppNavigation
import com.example.integradora.ui.theme.IntegradoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val context = LocalContext.current
            // Leer la preferencia guardada al iniciar la aplicación (predeterminado: oscuro)
            var isDarkTheme by rememberSaveable {
                mutableStateOf(ThemePreferences.readDarkTheme(context))
            }

            // Actualiza las barras del sistema dinámicamente según el tema activo
            LaunchedEffect(isDarkTheme) {
                enableEdgeToEdge(
                    statusBarStyle = if (isDarkTheme) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    },
                    navigationBarStyle = if (isDarkTheme) {
                        SystemBarStyle.dark(Color.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    },
                )
            }

            // Aplicar el tema seleccionado a la app y pasar el control a AppNavigation
            IntegradoraTheme(darkTheme = isDarkTheme) {
                AppNavigation(
                    isDarkTheme = isDarkTheme,
                    onDarkThemeChange = { newValue ->
                        isDarkTheme = newValue
                        // Guardar la preferencia en SharedPreferences
                        ThemePreferences.saveDarkTheme(context, newValue)
                    },
                )
            }
        }
    }
}
