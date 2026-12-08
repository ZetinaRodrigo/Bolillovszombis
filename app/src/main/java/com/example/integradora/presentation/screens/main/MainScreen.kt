package com.example.integradora.presentation.screens.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.integradora.components.GameButton
import com.example.integradora.components.GameButtonStyle
import com.example.integradora.components.GameCard
import com.example.integradora.components.Spacer16
import com.example.integradora.components.Spacer8
import com.example.integradora.data.PlayerProfile
import com.example.integradora.data.SessionManager
import com.example.integradora.ui.theme.IntegradoraTheme
import java.util.Locale

fun formatAbbreviatedNumber(value: Int): String {
    return when {
        value >= 1_000_000 -> String.format(Locale.US, "%.1fM", value / 1_000_000.0).replace(".0M", "M")
        value > 9_999 -> String.format(Locale.US, "%.1fK", value / 1_000.0).replace(".0K", "K")
        else -> String.format(Locale.US, "%,d", value)
    }
}

fun formatPlaytime(seconds: Int): String {
    return when {
        seconds >= 3600 -> {
            val hours = seconds / 3600
            val mins = (seconds % 3600) / 60
            "${hours}H ${"%02d".format(mins)}M"
        }
        seconds > 0 -> {
            val mins = seconds / 60
            "$mins MIN"
        }
        else -> "0 MIN"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    mainViewModel: MainViewModel = remember { MainViewModel() },
    onMenuClick: () -> Unit = {},
    onNavigateToStore: () -> Unit = {},
    onSessionExpired: () -> Unit = {},
) {
    val uiState by mainViewModel.uiState.collectAsState()
    val currentCustomer = SessionManager.getCustomer()
    val displayName = currentCustomer?.firstName?.ifBlank { null } ?: "SOBREVIVIENTE"

    LaunchedEffect(uiState.isSessionExpired) {
        if (uiState.isSessionExpired) {
            onSessionExpired()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "BOLILLO VS ZOMBI",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onMenuClick) {
                        Text(
                            text = "☰",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                ),
            )
        },
        bottomBar = {
            Column {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 2.dp,
                )
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                ) {
                    NavigationBarItem(
                        selected = true,
                        onClick = { /* Ya estamos en Principal */ },
                        icon = { Text(text = "🏠") },
                        label = {
                            Text(
                                text = "PRINCIPAL",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        ),
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = onNavigateToStore,
                        icon = { Text(text = "🛒") },
                        label = {
                            Text(
                                text = "TIENDA",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        ),
                    )
                }
            }
        },
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Saludo ocupando 2 columnas
            item(span = { GridItemSpan(2) }) {
                Text(
                    text = "HOLA, ${displayName.uppercase()}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            if (uiState.isLoading) {
                // Estado de Carga
                item(span = { GridItemSpan(2) }) {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = "CARGANDO...",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.tertiary,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            } else if (uiState.errorMessage != null) {
                // Estado de Error
                item(span = { GridItemSpan(2) }) {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = uiState.errorMessage ?: "ERROR AL CARGAR",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center,
                            )
                            Spacer16()
                            GameButton(
                                text = "REINTENTAR",
                                style = GameButtonStyle.Primary,
                                onClick = { mainViewModel.loadProfile() },
                            )
                        }
                    }
                }
            } else if (uiState.profile != null) {
                val profile = uiState.profile!!

                // Tarjeta 1: ZOMBIS
                item {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start,
                        ) {
                            Text(
                                text = "ZOMBIS",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer8()
                            Text(
                                text = formatAbbreviatedNumber(profile.totalZombiesKilled),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                // Tarjeta 2: PARTIDAS
                item {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start,
                        ) {
                            Text(
                                text = "PARTIDAS",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer8()
                            Text(
                                text = formatAbbreviatedNumber(profile.totalRuns),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                // Tarjeta 3: RÉCORD
                item {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start,
                        ) {
                            Text(
                                text = "RÉCORD",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer8()
                            Text(
                                text = formatAbbreviatedNumber(profile.bestRun),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.tertiary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "ZOMBIS EN UNA PARTIDA",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                // Tarjeta 4: TIEMPO
                item {
                    GameCard(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.Start,
                        ) {
                            Text(
                                text = "TIEMPO",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer8()
                            Text(
                                text = formatPlaytime(profile.totalPlaytimeSeconds),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.tertiary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Con Datos")
@Composable
fun MainScreenPreview() {
    IntegradoraTheme {
        MainScreenContentPreview(
            state = MainState(
                isLoading = false,
                profile = PlayerProfile(
                    totalRuns = 84,
                    totalZombiesKilled = 1284,
                    bestRun = 350,
                    totalPlaytimeSeconds = 11100,
                ),
            ),
        )
    }
}

@Preview(showBackground = true, name = "Estado de Carga")
@Composable
fun MainScreenLoadingPreview() {
    IntegradoraTheme {
        MainScreenContentPreview(
            state = MainState(isLoading = true),
        )
    }
}

@Preview(showBackground = true, name = "Estado de Error")
@Composable
fun MainScreenErrorPreview() {
    IntegradoraTheme {
        MainScreenContentPreview(
            state = MainState(isLoading = false, errorMessage = "No hay conexión"),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScreenContentPreview(state: MainState) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BOLILLO VS ZOMBI", style = MaterialTheme.typography.titleLarge) },
            )
        },
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(span = { GridItemSpan(2) }) {
                Text(
                    text = "HOLA, SOBREVIVIENTE",
                    style = MaterialTheme.typography.titleLarge,
                )
            }
            if (state.isLoading) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("CARGANDO...", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.tertiary)
                        }
                    }
                }
            } else if (state.errorMessage != null) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(state.errorMessage, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.error)
                            Spacer16()
                            GameButton(text = "REINTENTAR", style = GameButtonStyle.Primary, onClick = {})
                        }
                    }
                }
            } else if (state.profile != null) {
                item {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("ZOMBIS", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer8()
                            Text(formatAbbreviatedNumber(state.profile.totalZombiesKilled), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                item {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("PARTIDAS", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer8()
                            Text(formatAbbreviatedNumber(state.profile.totalRuns), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
                item {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("RÉCORD", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer8()
                            Text(formatAbbreviatedNumber(state.profile.bestRun), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.tertiary)
                            Text("ZOMBIS EN UNA PARTIDA", style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                item {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("TIEMPO", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer8()
                            Text(formatPlaytime(state.profile.totalPlaytimeSeconds), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.tertiary)
                        }
                    }
                }
            }
        }
    }
}
