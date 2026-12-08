package com.example.integradora.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.integradora.data.GameCharacter
import com.example.integradora.ui.theme.IntegradoraTheme

@Composable
fun CharacterCard(
    character: GameCharacter,
    isEquipping: Boolean = false,
    isAnyEquipping: Boolean = false,
    isStoreMode: Boolean = false,
    onEquipClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val borderColor = if (character.equipped) {
        MaterialTheme.colorScheme.primary
    } else if (!character.unlocked && isStoreMode) {
        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    } else {
        MaterialTheme.colorScheme.outline
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, borderColor),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Placeholder cuadrado para la imagen usando la inicial
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        color = if (!character.unlocked && isStoreMode) {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        shape = RoundedCornerShape(4.dp),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = character.name.take(1).uppercase(),
                    style = MaterialTheme.typography.titleLarge,
                    color = if (!character.unlocked && isStoreMode) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                )
            }

            Spacer8()

            Text(
                text = character.name.uppercase(),
                style = MaterialTheme.typography.titleMedium,
                color = if (!character.unlocked && isStoreMode) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )

            if (character.abilityName.isNotBlank()) {
                Spacer8()
                Text(
                    text = character.abilityName,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = if (!character.unlocked && isStoreMode) {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    } else {
                        MaterialTheme.colorScheme.secondary
                    },
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            Spacer8()

            if (isStoreMode) {
                if (character.unlocked) {
                    Text(
                        text = "EN MI MOCHILA",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                } else {
                    Text(
                        text = "BLOQUEADO",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.outline,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                if (character.equipped) {
                    GameButton(
                        text = "EQUIPADO",
                        onClick = {},
                        enabled = false,
                        style = GameButtonStyle.Primary,
                    )
                } else if (isEquipping) {
                    GameButton(
                        text = "EQUIPANDO...",
                        onClick = {},
                        enabled = false,
                        style = GameButtonStyle.Primary,
                    )
                } else {
                    GameButton(
                        text = "EQUIPAR",
                        onClick = onEquipClick,
                        enabled = !isAnyEquipping,
                        style = GameButtonStyle.Primary,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Mochila Equipado")
@Composable
fun CharacterCardEquippedPreview() {
    IntegradoraTheme {
        CharacterCard(
            character = GameCharacter(
                code = "bolillo_def",
                name = "Bolillo Clásico Supremo de Tlaxcala",
                description = "El héroe panadero",
                abilityName = "Ataque Crujiente",
                abilityDescription = "Lanza migajas",
                unlocked = true,
                equipped = true,
            ),
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Tienda Bloqueado")
@Composable
fun CharacterCardLockedStorePreview() {
    IntegradoraTheme {
        CharacterCard(
            character = GameCharacter(
                code = "bolillo_gold",
                name = "Bolillo Dorado Legendario del Centro",
                description = "Bolillo brillante",
                abilityName = "Furia de Mantequilla",
                abilityDescription = "Resbalón veloz",
                unlocked = false,
                equipped = false,
            ),
            isStoreMode = true,
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, name = "Tienda En Mochila")
@Composable
fun CharacterCardUnlockedStorePreview() {
    IntegradoraTheme {
        CharacterCard(
            character = GameCharacter(
                code = "bolillo_def",
                name = "Bolillo Clásico",
                description = "Héroe",
                abilityName = "Ataque Crujiente",
                abilityDescription = "Lanza migajas",
                unlocked = true,
                equipped = true,
            ),
            isStoreMode = true,
            modifier = Modifier.padding(16.dp),
        )
    }
}
