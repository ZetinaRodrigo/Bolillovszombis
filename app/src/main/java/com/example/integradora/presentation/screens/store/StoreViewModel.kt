package com.example.integradora.presentation.screens.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.integradora.data.GameRepository
import com.example.integradora.data.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StoreViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(StoreState())
    val uiState: StateFlow<StoreState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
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
            val result = GameRepository.getCharacters(token)
            if (result.isSuccess) {
                val list = result.getOrNull() ?: emptyList()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        characters = list,
                        errorMessage = null,
                    )
                }
            } else {
                val errorMsg = result.exceptionOrNull()?.message ?: "Error al obtener la tienda"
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

    fun refresh() {
        loadCharacters()
    }
}
