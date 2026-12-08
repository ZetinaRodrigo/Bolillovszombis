package com.example.integradora.presentation.screens.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.integradora.data.GameRepository
import com.example.integradora.data.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainState())
    val uiState: StateFlow<MainState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        val token = SessionManager.getToken()
        if (token.isNullOrBlank()) {
            SessionManager.clearSession()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    isSessionExpired = true,
                    errorMessage = "Tu sesión expiró, inicia sesión otra vez",
                )
            }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null, isSessionExpired = false) }

        viewModelScope.launch {
            val result = GameRepository.getProfile(token)
            if (result.isSuccess) {
                val profile = result.getOrNull()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        profile = profile,
                        errorMessage = null,
                    )
                }
            } else {
                val errorMsg = result.exceptionOrNull()?.message ?: "Error al obtener estadísticas"
                if (errorMsg.contains("expiró", ignoreCase = true)) {
                    SessionManager.clearSession()
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSessionExpired = true,
                            errorMessage = "Tu sesión expiró, inicia sesión otra vez",
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = errorMsg,
                        )
                    }
                }
            }
        }
    }
}
