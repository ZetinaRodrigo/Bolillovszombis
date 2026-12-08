package com.example.integradora.presentation.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.integradora.R
import com.example.integradora.components.DefaultTextFieldIcon
import com.example.integradora.components.DefaultTextFieldPassword
import com.example.integradora.components.GameButton
import com.example.integradora.components.GameButtonStyle
import com.example.integradora.components.Spacer16
import com.example.integradora.components.Spacer24
import com.example.integradora.components.Spacer8
import com.example.integradora.ui.theme.IntegradoraTheme

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = remember { LoginViewModel() },
    onLoginClick: () -> Unit = {},
) {
    val uiState by loginViewModel.uiState.collectAsState()
    val backgroundColor = MaterialTheme.colorScheme.background

    LaunchedEffect(uiState.loginSuccess) {
        if (uiState.loginSuccess) {
            onLoginClick()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Cabecera con portada del juego (incluye logo) y degradado
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
            ) {
                Image(
                    bitmap = ImageBitmap.imageResource(id = R.drawable.bg_cover),
                    contentDescription = "Portada Bolillo VS Zombis",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    filterQuality = FilterQuality.None,
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    backgroundColor.copy(alpha = 0.5f),
                                    backgroundColor,
                                ),
                            ),
                        ),
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Obsidiana Interactive",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer24()

                DefaultTextFieldIcon(
                    value = uiState.email,
                    onValueChange = { loginViewModel.onEmailChange(it) },
                    label = "Email / Username",
                )

                Spacer16()

                DefaultTextFieldPassword(
                    value = uiState.password,
                    onValueChange = { loginViewModel.onPasswordChange(it) },
                    label = "Password",
                )

                if (uiState.errorMessage != null) {
                    Spacer8()
                    Text(
                        text = uiState.errorMessage ?: "",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                Spacer24()

                GameButton(
                    text = if (uiState.isLoading) "INICIANDO..." else "INICIAR SESIÓN",
                    style = GameButtonStyle.Primary,
                    enabled = !uiState.isLoading,
                    onClick = {
                        loginViewModel.onLoginClick()
                    },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    IntegradoraTheme {
        LoginScreen()
    }
}
