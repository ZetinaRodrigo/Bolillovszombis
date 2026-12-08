package com.example.integradora.data

object SessionManager {
    private var token: String? = null
    private var customer: Customer? = null

    fun setToken(newToken: String) {
        token = newToken
    }

    fun getToken(): String? = token

    fun setCustomer(newCustomer: Customer?) {
        customer = newCustomer
    }

    fun getCustomer(): Customer? = customer

    fun clearSession() {
        token = null
        customer = null
    }

    fun isLoggedIn(): Boolean = !token.isNullOrBlank()
}
