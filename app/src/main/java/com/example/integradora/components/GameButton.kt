package com.example.integradora.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.integradora.ui.theme.IntegradoraTheme

enum class GameButtonStyle {
    Primary,
    Success,
    Danger,
}

@Composable
fun GameButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: GameButtonStyle = GameButtonStyle.Primary,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val surfaceColor = MaterialTheme.colorScheme.surface
    val primaryColor = MaterialTheme.colorScheme.primary

    val textColor = if (enabled) {
        when (style) {
            GameButtonStyle.Primary -> MaterialTheme.colorScheme.secondary
            GameButtonStyle.Success -> MaterialTheme.colorScheme.primary
            GameButtonStyle.Danger -> MaterialTheme.colorScheme.error
        }
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
    }

    val containerColor = if (!enabled) {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    } else if (isPressed) {
        primaryColor.copy(alpha = 0.12f).compositeOver(surfaceColor)
    } else {
        surfaceColor
    }

    val borderColor = if (!enabled) {
        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    } else if (isPressed) {
        MaterialTheme.colorScheme.tertiary
    } else {
        MaterialTheme.colorScheme.outline
    }

    val yOffset = if (enabled && isPressed) 2.dp else 0.dp

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .offset(y = yOffset)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            ),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(2.dp, borderColor),
        color = containerColor,
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = text.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = textColor,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameButtonPreview() {
    IntegradoraTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            GameButton(
                text = "Iniciar Sesión",
                onClick = {},
                style = GameButtonStyle.Primary,
            )
            GameButton(
                text = "Jugar Partida",
                onClick = {},
                style = GameButtonStyle.Success,
            )
            GameButton(
                text = "Cerrar Sesión",
                onClick = {},
                style = GameButtonStyle.Danger,
            )
            GameButton(
                text = "Botón Deshabilitado",
                onClick = {},
                style = GameButtonStyle.Primary,
                enabled = false,
            )
        }
    }
}
