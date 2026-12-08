package com.example.integradora.presentation.screens.items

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
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.text.font.FontWeight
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
fun ItemsScreen(
    itemsViewModel: ItemsViewModel = remember { ItemsViewModel() },
    onMenuClick: () -> Unit = {},
    onNavigateToStore: () -> Unit = {},
    onSessionExpired: () -> Unit = {},
) {
    val uiState by itemsViewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.isSessionExpired) {
        if (uiState.isSessionExpired) {
            onSessionExpired()
        }
    }

    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            itemsViewModel.clearSnackbarMessage()
        }
    }

    val unlockedCharacters = uiState.characters.filter { it.unlocked }
    val equippedCharacter = unlockedCharacters.find { it.equipped }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "TU MOCHILA",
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
        snackbarHost = { SnackbarHost(snackbarHostState) },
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
            // Tarjeta de personaje equipado ocupando 2 columnas
            item(span = { GridItemSpan(2) }) {
                GameCard(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                    ) {
                        Text(
                            text = "PERSONAJE EQUIPADO",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.tertiary,
                        )
                        Spacer8()
                        Text(
                            text = equippedCharacter?.name?.uppercase() ?: "NINGUNO",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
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
                                onClick = { itemsViewModel.loadCharacters() },
                            )
                        }
                    }
                }
            } else if (unlockedCharacters.isEmpty()) {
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
                                text = "TU MOCHILA ESTÁ VACÍA",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                            )
                            Spacer8()
                            Text(
                                text = "Consigue personajes en la tienda para equiparlos aquí.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                            Spacer16()
                            GameButton(
                                text = "IR A LA TIENDA",
                                onClick = onNavigateToStore,
                                style = GameButtonStyle.Primary,
                            )
                        }
                    }
                }
            } else {
                // Lista de personajes desbloqueados
                items(unlockedCharacters, key = { it.code }) { character ->
                    CharacterCard(
                        character = character,
                        isEquipping = (character.code == uiState.equippingCode),
                        isAnyEquipping = (uiState.equippingCode != null),
                        onEquipClick = { itemsViewModel.onEquip(character.code) },
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Con Personajes Desbloqueados")
@Composable
fun ItemsScreenPreview() {
    IntegradoraTheme {
        ItemsScreenContentPreview(
            state = ItemsState(
                isLoading = false,
                characters = listOf(
                    GameCharacter(
                        code = "bolillo_super",
                        name = "Bolillo Super Mega Caliente Tlaxcala",
                        description = "Increíble",
                        abilityName = "Impacto Dorado",
                        abilityDescription = "Genera onda expansiva",
                        unlocked = true,
                        equipped = true,
                    ),
                    GameCharacter(
                        code = "bolillo_zombi",
                        name = "Bolillo Zombi",
                        description = "Infectado",
                        abilityName = "Mordida Crujiente",
                        abilityDescription = "Infesta enemigos",
                        unlocked = true,
                        equipped = false,
                    ),
                ),
            ),
        )
    }
}

@Preview(showBackground = true, name = "Mochila Carga")
@Composable
fun ItemsScreenLoadingPreview() {
    IntegradoraTheme {
        ItemsScreenContentPreview(
            state = ItemsState(isLoading = true),
        )
    }
}

@Preview(showBackground = true, name = "Mochila Error")
@Composable
fun ItemsScreenErrorPreview() {
    IntegradoraTheme {
        ItemsScreenContentPreview(
            state = ItemsState(isLoading = false, errorMessage = "No hay conexión"),
        )
    }
}

@Preview(showBackground = true, name = "Mochila Vacía")
@Composable
fun ItemsScreenEmptyPreview() {
    IntegradoraTheme {
        ItemsScreenContentPreview(
            state = ItemsState(isLoading = false, characters = emptyList()),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ItemsScreenContentPreview(state: ItemsState) {
    val unlockedCharacters = state.characters.filter { it.unlocked }
    val equippedCharacter = unlockedCharacters.find { it.equipped }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TU MOCHILA", style = MaterialTheme.typography.titleLarge) },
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
                        Text("PERSONAJE EQUIPADO", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.tertiary)
                        Spacer8()
                        Text(
                            text = equippedCharacter?.name?.uppercase() ?: "NINGUNO",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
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
            } else if (unlockedCharacters.isEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    GameCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("TU MOCHILA ESTÁ VACÍA", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                            Spacer8()
                            Text("Consigue personajes en la tienda para equiparlos aquí.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer16()
                            GameButton(text = "IR A LA TIENDA", onClick = {}, style = GameButtonStyle.Primary)
                        }
                    }
                }
            } else {
                items(unlockedCharacters, key = { it.code }) { character ->
                    CharacterCard(character = character)
                }
            }
        }
    }
}
