package com.example.integradora.presentation.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.integradora.components.GameCard
import com.example.integradora.components.SettingSliderRow
import com.example.integradora.components.SettingSwitchRow
import com.example.integradora.components.Spacer16
import com.example.integradora.components.Spacer8
import com.example.integradora.ui.theme.IntegradoraTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onMenuClick: () -> Unit = {},
    isDarkTheme: Boolean = true,
    onDarkThemeChange: (Boolean) -> Unit = {},
) {
    var musicEnabled by rememberSaveable { mutableStateOf(true) }
    var sfxEnabled by rememberSaveable { mutableStateOf(true) }
    var volumeValue by rememberSaveable { mutableFloatStateOf(0.8f) }
    var vibrationEnabled by rememberSaveable { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "CONFIGURACIÓN",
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
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            // Sección APARIENCIA
            Text(
                text = "APARIENCIA",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.tertiary,
            )
            Spacer8()
            GameCard(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    SettingSwitchRow(
                        label = "MODO OSCURO",
                        checked = isDarkTheme,
                        onCheckedChange = onDarkThemeChange,
                    )
                }
            }

            Spacer16()

            // Sección SONIDO
            Text(
                text = "SONIDO",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.tertiary,
            )
            Spacer8()
            GameCard(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    SettingSwitchRow(
                        label = "MÚSICA",
                        checked = musicEnabled,
                        onCheckedChange = { musicEnabled = it },
                    )
                    Spacer8()
                    SettingSwitchRow(
                        label = "EFECTOS",
                        checked = sfxEnabled,
                        onCheckedChange = { sfxEnabled = it },
                    )
                    Spacer8()
                    SettingSliderRow(
                        label = "VOLUMEN",
                        value = volumeValue,
                        onValueChange = { volumeValue = it },
                    )
                }
            }

            Spacer16()

            // Sección CONTROLES
            Text(
                text = "CONTROLES",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.tertiary,
            )
            Spacer8()
            GameCard(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    SettingSwitchRow(
                        label = "VIBRACIÓN",
                        checked = vibrationEnabled,
                        onCheckedChange = { vibrationEnabled = it },
                    )
                }
            }

            Spacer16()

            // Sección ACERCA DE
            Text(
                text = "ACERCA DE",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.tertiary,
            )
            Spacer8()
            GameCard(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(
                        text = "BOLILLO VS ZOMBI",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer8()
                    Text(
                        text = "APP MÓVIL V0.1",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Configuración - Tema Oscuro")
@Composable
fun SettingsScreenDarkPreview() {
    IntegradoraTheme(darkTheme = true) {
        SettingsScreen(isDarkTheme = true)
    }
}

@Preview(showBackground = true, name = "Configuración - Tema Claro")
@Composable
fun SettingsScreenLightPreview() {
    IntegradoraTheme(darkTheme = false) {
        SettingsScreen(isDarkTheme = false)
    }
}
