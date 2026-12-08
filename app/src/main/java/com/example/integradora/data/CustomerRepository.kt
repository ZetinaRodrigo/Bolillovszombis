package com.example.integradora.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object CustomerRepository {

    suspend fun getCustomer(token: String): Result<Customer> {
        return withContext(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                val url = URL("${ApiConfig.BASE_URL}/store/customers/me")
                connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"
                connection.setRequestProperty("Accept", "application/json")
                connection.setRequestProperty("Authorization", "Bearer $token")
                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                val publishableKey = ApiConfig.PUBLISHABLE_KEY
                if (publishableKey.isNotBlank() && publishableKey != "PEGAR_AQUI") {
                    connection.setRequestProperty("x-publishable-api-key", publishableKey)
                }

                val statusCode = connection.responseCode

                if (statusCode == HttpURLConnection.HTTP_OK) {
                    val response = connection.inputStream.bufferedReader().use { it.readText() }
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.has("customer")) {
                        val customerObj = jsonResponse.getJSONObject("customer")
                        val email = customerObj.optString("email", "")
                        val firstNameRaw = if (customerObj.isNull("first_name")) null else customerObj.optString("first_name")
                        val lastNameRaw = if (customerObj.isNull("last_name")) null else customerObj.optString("last_name")

                        val customer = Customer(
                            email = email,
                            firstName = if (firstNameRaw.isNullOrBlank()) null else firstNameRaw,
                            lastName = if (lastNameRaw.isNullOrBlank()) null else lastNameRaw,
                        )
                        Result.success(customer)
                    } else {
                        Result.failure(Exception("Respuesta de perfil inválida"))
                    }
                } else if (statusCode == 401) {
                    Result.failure(Exception("Tu sesión expiró, inicia sesión otra vez"))
                } else {
                    Result.failure(Exception("No se pudo obtener el perfil ($statusCode)"))
                }
            } catch (_: Exception) {
                Result.failure(Exception("No hay conexión"))
            } finally {
                connection?.disconnect()
            }
        }
    }
}
