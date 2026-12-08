package com.example.integradora.presentation.screens.store

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.integradora.components.CharacterCard
import com.example.integradora.components.GameButton
import com.example.integradora.components.GameButtonStyle
import com.example.integradora.components.GameCard
import com.example.integradora.components.Spacer16
import com.example.integradora.components.Spacer8
import com.example.integradora.data.GameCharacter
import com.example.integradora.ui.theme.IntegradoraTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreScreen(
    storeViewModel: StoreViewModel = remember { StoreViewModel() },
    onMenuClick: () -> Unit = {},
    onNavigateToMain: () -> Unit = {},
    onSessionExpired: () -> Unit = {},
) {
    val uiState by storeViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSessionExpired) {
        if (uiState.isSessionExpired) {
            onSessionExpired()
        }
    }

    val sortedCharacters = uiState.characters.sortedBy { it.unlocked }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "TIENDA",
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
                        selected = false,
                        onClick = onNavigateToMain,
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
                        selected = true,
                        onClick = { /* Ya estamos en Tienda */ },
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
            // Tarjeta informativa ocupando 2 columnas
            item(span = { GridItemSpan(2) }) {
                GameCard(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                    ) {
                        Text(
                            text = "SE DESBLOQUEAN EN LA TIENDA WEB",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                        Spacer8()
                        Text(
                            text = "LAS COMPRAS SE HACEN EN LA WEB. DESPUÉS DE COMPRAR, ACTUALIZA AQUÍ.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer16()
                        GameButton(
                            text = "ACTUALIZAR",
                            onClick = { storeViewModel.refresh() },
                            style = GameButtonStyle.Success,
                        )
                    }
                }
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
                                onClick = { storeViewModel.refresh() },
                            )
                        }
                    }
                }
            } else if (sortedCharacters.isEmpty()) {
                // Estado Vacío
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
                                text = "SIN PERSONAJES POR AHORA",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            } else {
                // Lista de personajes
                items(sortedCharacters, key = { it.code }) { character ->
                    CharacterCard(
                        character = character,
                        isStoreMode = true,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Tienda Mezclada")
@Composable
fun StoreScreenPreview() {
    IntegradoraTheme {
        StoreScreenContentPreview(
            state = StoreState(
                isLoading = false,
                characters = listOf(
                    GameCharacter(
                        code = "bolillo_gold",
                        name = "Bolillo Dorado Legendario de Tlaxcala",
                        description = "Bolillo brillante",
                        abilityName = "Furia de Mantequilla Rapida",
                        abilityDescription = "Resbalón",
                        unlocked = false,
                        equipped = false,
                    ),
                    GameCharacter(
                        code = "bolillo_def",
                        name = "Bolillo Clásico",
                        description = "Héroe panadero",
                        abilityName = "Ataque Crujiente",
                        abilityDescription = "Lanza migajas",
                        unlocked = true,
                        equipped = true,
                    ),
                ),
            ),
        )
    }
}

@Preview(showBackground = true, name = "Tienda Carga")
@Composable
fun StoreScreenLoadingPreview() {
    IntegradoraTheme {
        StoreScreenContentPreview(
            state = StoreState(isLoading = true),
        )
    }
}

@Preview(showBackground = true, name = "Tienda Error")
@Composable
fun StoreScreenErrorPreview() {
    IntegradoraTheme {
        StoreScreenContentPreview(
            state = StoreState(isLoading = false, errorMessage = "No hay conexión"),
        )
    }
}

@Preview(showBackground = true, name = "Tienda Vacía")
@Composable
fun StoreScreenEmptyPreview() {
    IntegradoraTheme {
        StoreScreenContentPreview(
            state = StoreState(isLoading = false, characters = emptyList()),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StoreScreenContentPreview(state: StoreState) {
    val sortedCharacters = state.characters.sortedBy { it.unlocked }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TIENDA", style = MaterialTheme.typography.titleLarge) },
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
                GameCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "SE DESBLOQUEAN EN LA TIENDA WEB",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                        Spacer8()
                        Text(
                            text = "LAS COMPRAS SE HACEN EN LA WEB. DESPUÉS DE COMPRAR, ACTUALIZA AQUÍ.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer16()
                        GameButton(text = "ACTUALIZAR", onClick = {}, style = GameButtonStyle.Success)
                    }
                }
            }

            if (state.isLoading) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("CARGANDO...", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.tertiary)
                        }
                    }
                }
            } else if (state.errorMessage != null) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(state.errorMessage, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.error)
                            Spacer16()
                            GameButton(text = "REINTENTAR", style = GameButtonStyle.Primary, onClick = {})
                        }
                    }
                }
            } else if (sortedCharacters.isEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("SIN PERSONAJES POR AHORA", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            } else {
                items(sortedCharacters, key = { it.code }) { character ->
                    CharacterCard(character = character, isStoreMode = true)
                }
            }
        }
    }
}
