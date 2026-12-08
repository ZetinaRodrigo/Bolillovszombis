package com.example.integradora.presentation.screens.main

import com.example.integradora.data.PlayerProfile

data class MainState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val profile: PlayerProfile? = null,
    val isSessionExpired: Boolean = false,
)
