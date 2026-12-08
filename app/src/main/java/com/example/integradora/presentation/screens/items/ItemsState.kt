package com.example.integradora.presentation.screens.items

import com.example.integradora.data.GameCharacter

data class ItemsState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val characters: List<GameCharacter> = emptyList(),
    val isSessionExpired: Boolean = false,
    val equippingCode: String? = null,
    val snackbarMessage: String? = null,
)
