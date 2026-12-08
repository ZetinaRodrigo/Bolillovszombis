package com.example.integradora.presentation.screens.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.integradora.data.AuthRepository
import com.example.integradora.data.CustomerRepository
import com.example.integradora.data.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginState())
    val uiState: StateFlow<LoginState> = _uiState.asStateFlow()

    fun onEmailChange(newEmail: String) {
        _uiState.update { it.copy(email = newEmail, errorMessage = null) }
    }

    fun onPasswordChange(newPassword: String) {
        _uiState.update { it.copy(password = newPassword, errorMessage = null) }
    }

    fun onErrorShown() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun onLoginClick() {
        val current = _uiState.value
        val email = current.email.trim()
        val password = current.password

        if (email.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "Ingresa tu correo") }
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(errorMessage = "Correo no válido") }
            return
        }

        if (password.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "Ingresa tu contraseña") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            val loginResult = AuthRepository.login(email, password)
            if (loginResult.isSuccess) {
                val token = loginResult.getOrNull() ?: ""
                SessionManager.setToken(token)

                // Obtener perfil del cliente
                val customerResult = CustomerRepository.getCustomer(token)
                if (customerResult.isSuccess) {
                    val customer = customerResult.getOrNull()
                    SessionManager.setCustomer(customer)
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            loginSuccess = true,
                            password = "",
                        )
                    }
                } else {
                    val errorMsg = customerResult.exceptionOrNull()?.message ?: ""
                    if (errorMsg.contains("expiró", ignoreCase = true)) {
                        SessionManager.clearSession()
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = "Tu sesión expiró, inicia sesión otra vez",
                            )
                        }
                    } else {
                        // Con cualquier otro error, entra igual y usa "SOBREVIVIENTE"
                        SessionManager.setCustomer(null)
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                loginSuccess = true,
                                password = "",
                            )
                        }
                    }
                }
            } else {
                val errorMsg = loginResult.exceptionOrNull()?.message ?: "Error al iniciar sesión"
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
