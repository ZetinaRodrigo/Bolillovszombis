package com.example.integradora.presentation.screens.store

import com.example.integradora.data.GameCharacter

data class StoreState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val characters: List<GameCharacter> = emptyList(),
    val isSessionExpired: Boolean = false,
)
