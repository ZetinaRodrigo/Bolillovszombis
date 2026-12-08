package com.example.integradora.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.integradora.data.SkinItem
import com.example.integradora.data.SkinRarity
import com.example.integradora.data.fakeSkins
import com.example.integradora.ui.theme.IntegradoraTheme

@Composable
fun SkinCard(
    skin: SkinItem,
    modifier: Modifier = Modifier,
    onBuyClick: () -> Unit = {},
    buttonText: String? = null,
    buttonStyle: GameButtonStyle? = null,
    buttonEnabled: Boolean? = null,
    onButtonClick: (() -> Unit)? = null,
) {
    val borderColor = when (skin.rarity) {
        SkinRarity.COMMON -> MaterialTheme.colorScheme.outline
        SkinRarity.RARE -> MaterialTheme.colorScheme.primary
        SkinRarity.EPIC -> MaterialTheme.colorScheme.secondary
    }

    val finalButtonText = buttonText ?: if (skin.isOwned) "EN MOCHILA" else "COMPRAR"
    val finalButtonStyle = buttonStyle ?: if (skin.isOwned) GameButtonStyle.Primary else GameButtonStyle.Success
    val finalButtonEnabled = buttonEnabled ?: !skin.isOwned
    val finalButtonClick = onButtonClick ?: onBuyClick

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, borderColor),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
        ) {
            // Recuadro cuadrado con la inicial del nombre como placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(4.dp),
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = skin.name.take(1).uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 32.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                // Etiqueta "NUEVO" si isNew
                if (skin.isNew) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(4.dp)
                            .background(
                                color = MaterialTheme.colorScheme.tertiary,
                                shape = RoundedCornerShape(2.dp),
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                    ) {
                        Text(
                            text = "NUEVO",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 10.sp),
                            color = MaterialTheme.colorScheme.onTertiary,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            Spacer8()

            // Nombre de la skin (minLines = 2, maxLines = 2)
            Text(
                text = skin.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer8()

            // Precio alineado al fondo con Spacer weight
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (skin.price > 0) "%,d MONEDAS".format(skin.price) else "GRATIS",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.weight(1f, fill = false))
            Spacer16()

            // Botón configurable
            GameButton(
                text = finalButtonText,
                style = finalButtonStyle,
                enabled = finalButtonEnabled,
                onClick = finalButtonClick,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SkinCardPreview() {
    IntegradoraTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            SkinCard(
                skin = fakeSkins()[0],
                modifier = Modifier.weight(1f),
            )
            SkinCard(
                skin = fakeSkins()[2],
                modifier = Modifier.weight(1f),
            )
        }
    }
}
