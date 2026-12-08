package com.example.integradora.presentation.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import com.example.integradora.R
import com.example.integradora.data.SessionManager
import com.example.integradora.presentation.screens.help.HelpScreen
import com.example.integradora.presentation.screens.items.ItemsScreen
import com.example.integradora.presentation.screens.login.LoginScreen
import com.example.integradora.presentation.screens.main.MainScreen
import com.example.integradora.presentation.screens.news.NewsScreen
import com.example.integradora.presentation.screens.settings.SettingsScreen
import com.example.integradora.presentation.screens.store.StoreScreen
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(
    isDarkTheme: Boolean = true,
    onDarkThemeChange: (Boolean) -> Unit = {},
) {
    var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.Login) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val onOpenDrawer = {
        scope.launch { drawerState.open() }
    }

    val onCloseDrawerAndNavigate: (AppScreen) -> Unit = { targetScreen ->
        currentScreen = targetScreen
        scope.launch { drawerState.close() }
    }

    if (currentScreen is AppScreen.Login) {
        LoginScreen(
            onLoginClick = { currentScreen = AppScreen.Main },
        )
    } else {
        val drawerBackgroundColor = MaterialTheme.colorScheme.surface

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = drawerBackgroundColor,
                ) {
                    // Encabezado con imagen bg_street y degradado
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),
                    ) {
                        Image(
                            bitmap = ImageBitmap.imageResource(id = R.drawable.bg_street),
                            contentDescription = "Calle Apocalíptica",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop,
                            alignment = Alignment.Center,
                            filterQuality = FilterQuality.None,
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            drawerBackgroundColor.copy(alpha = 0.6f),
                                            drawerBackgroundColor,
                                        ),
                                    ),
                                ),
                        )
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 2.dp,
                    )

                    // Opciones del menú
                    val menuItems = listOf(
                        Triple("PRINCIPAL", AppScreen.Main, currentScreen is AppScreen.Main),
                        Triple("TIENDA", AppScreen.Store, currentScreen is AppScreen.Store),
                        Triple("MOCHILA", AppScreen.Items, currentScreen is AppScreen.Items),
                        Triple("CONFIGURACIÓN", AppScreen.Settings, currentScreen is AppScreen.Settings),
                        Triple("NOTICIAS", AppScreen.News, currentScreen is AppScreen.News),
                        Triple("AYUDA", AppScreen.Help, currentScreen is AppScreen.Help),
                    )

                    menuItems.forEach { (label, screen, isSelected) ->
                        val itemModifier = if (isSelected) {
                            Modifier
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                                .border(2.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))
                        } else {
                            Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        }

                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            },
                            selected = isSelected,
                            onClick = { onCloseDrawerAndNavigate(screen) },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            modifier = itemModifier,
                        )
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 2.dp,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )

                    // Cerrar sesión
                    NavigationDrawerItem(
                        label = {
                            Text(
                                text = "CERRAR SESIÓN",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        selected = false,
                        onClick = {
                            SessionManager.clearSession()
                            onCloseDrawerAndNavigate(AppScreen.Login)
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            unselectedTextColor = MaterialTheme.colorScheme.error,
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    )
                }
            },
        ) {
            when (currentScreen) {
                is AppScreen.Main -> MainScreen(
                    onMenuClick = { onOpenDrawer() },
                    onNavigateToStore = { currentScreen = AppScreen.Store },
                    onSessionExpired = { currentScreen = AppScreen.Login },
                )
                is AppScreen.Store -> StoreScreen(
                    onMenuClick = { onOpenDrawer() },
                    onNavigateToMain = { currentScreen = AppScreen.Main },
                    onSessionExpired = { currentScreen = AppScreen.Login },
                )
                is AppScreen.Items -> ItemsScreen(
                    onMenuClick = { onOpenDrawer() },
                    onNavigateToStore = { currentScreen = AppScreen.Store },
                    onSessionExpired = { currentScreen = AppScreen.Login },
                )
                is AppScreen.Settings -> SettingsScreen(
                    onMenuClick = { onOpenDrawer() },
                    isDarkTheme = isDarkTheme,
                    onDarkThemeChange = onDarkThemeChange,
                )
                is AppScreen.News -> NewsScreen(
                    onMenuClick = { onOpenDrawer() },
                )
                is AppScreen.Help -> HelpScreen(
                    onMenuClick = { onOpenDrawer() },
                )
                else -> {}
            }
        }
    }
}
