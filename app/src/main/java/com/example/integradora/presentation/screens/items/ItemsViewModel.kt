package com.example.integradora.presentation.screens.items

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.integradora.data.GameRepository
import com.example.integradora.data.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ItemsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ItemsState())
    val uiState: StateFlow<ItemsState> = _uiState.asStateFlow()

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
                val errorMsg = result.exceptionOrNull()?.message ?: "Error al obtener la mochila"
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

    fun onEquip(code: String) {
        val token = SessionManager.getToken()
        if (token.isNullOrBlank()) {
            SessionManager.clearSession()
            _uiState.update { it.copy(isSessionExpired = true) }
            return
        }

        _uiState.update { it.copy(equippingCode = code) }

        viewModelScope.launch {
            val result = GameRepository.equipCharacter(token, code)
            if (result.isSuccess) {
                val equippedCode = result.getOrNull() ?: code
                _uiState.update { currentState ->
                    val updatedList = currentState.characters.map { char ->
                        char.copy(equipped = (char.code == equippedCode))
                    }
                    currentState.copy(
                        equippingCode = null,
                        characters = updatedList,
                    )
                }
            } else {
                val errorMsg = result.exceptionOrNull()?.message ?: "Error al equipar el personaje"
                if (errorMsg.contains("expiró", ignoreCase = true)) {
                    SessionManager.clearSession()
                    _uiState.update {
                        it.copy(
                            equippingCode = null,
                            isSessionExpired = true,
                            errorMessage = "Tu sesión expiró, inicia sesión otra vez",
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            equippingCode = null,
                            snackbarMessage = errorMsg,
                        )
                    }
                    loadCharacters()
                }
            }
        }
    }

    fun clearSnackbarMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
