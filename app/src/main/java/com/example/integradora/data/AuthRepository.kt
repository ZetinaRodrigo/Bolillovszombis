package com.example.integradora.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object AuthRepository {

    suspend fun login(email: String, password: String): Result<String> {
        return withContext(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                val url = URL("${ApiConfig.BASE_URL}/auth/customer/emailpass")
                connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "POST"
                connection.setRequestProperty("Content-Type", "application/json")
                connection.setRequestProperty("Accept", "application/json")
                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                val publishableKey = ApiConfig.PUBLISHABLE_KEY
                if (publishableKey.isNotBlank() && publishableKey != "PEGAR_AQUI") {
                    connection.setRequestProperty("x-publishable-api-key", publishableKey)
                }

                connection.doOutput = true

                val jsonBody = JSONObject().apply {
                    put("email", email)
                    put("password", password)
                }

                connection.outputStream.use { os ->
                    val input = jsonBody.toString().toByteArray(Charsets.UTF_8)
                    os.write(input, 0, input.size)
                }

                val statusCode = connection.responseCode

                if (statusCode == HttpURLConnection.HTTP_OK) {
                    val response = connection.inputStream.bufferedReader().use { it.readText() }
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.has("token")) {
                        val token = jsonResponse.getString("token")
                        Result.success(token)
                    } else {
                        Result.failure(Exception("Respuesta inválida del servidor"))
                    }
                } else if (statusCode == 401) {
                    Result.failure(Exception("Correo o contraseña incorrectos"))
                } else {
                    val errorStream = connection.errorStream
                    val errorMessage = if (errorStream != null) {
                        try {
                            val errorText = errorStream.bufferedReader().use { it.readText() }
                            val errorJson = JSONObject(errorText)
                            errorJson.optString("message", "Error al iniciar sesión ($statusCode)")
                        } catch (_: Exception) {
                            "Error al iniciar sesión ($statusCode)"
                        }
                    } else {
                        "Error al iniciar sesión ($statusCode)"
                    }
                    Result.failure(Exception(errorMessage))
                }
            } catch (_: Exception) {
                Result.failure(Exception("No hay conexión con el servidor"))
            } finally {
                connection?.disconnect()
            }
        }
    }
}
