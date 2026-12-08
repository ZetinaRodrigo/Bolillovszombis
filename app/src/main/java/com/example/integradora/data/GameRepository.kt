package com.example.integradora.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object GameRepository {

    suspend fun getProfile(token: String): Result<PlayerProfile> {
        return withContext(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                val url = URL("${ApiConfig.BASE_URL}/store/game/profile")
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

                    val totalRuns = jsonResponse.optInt("total_runs", 0)
                    val totalZombiesKilled = jsonResponse.optInt("total_zombies_killed", 0)
                    val bestRun = jsonResponse.optInt("best_run", 0)
                    val totalPlaytimeSeconds = jsonResponse.optInt("total_playtime_seconds", 0)

                    val equippedCharRaw = if (jsonResponse.isNull("equipped_character")) null else jsonResponse.optString("equipped_character")

                    val ownedCharsList = mutableListOf<String>()
                    if (jsonResponse.has("owned_characters") && !jsonResponse.isNull("owned_characters")) {
                        val ownedArray = jsonResponse.getJSONArray("owned_characters")
                        for (i in 0 until ownedArray.length()) {
                            ownedCharsList.add(ownedArray.getString(i))
                        }
                    }

                    val profile = PlayerProfile(
                        totalRuns = totalRuns,
                        totalZombiesKilled = totalZombiesKilled,
                        bestRun = bestRun,
                        totalPlaytimeSeconds = totalPlaytimeSeconds,
                        equippedCharacter = if (equippedCharRaw.isNullOrBlank()) null else equippedCharRaw,
                        ownedCharacters = ownedCharsList,
                    )
                    Result.success(profile)
                } else if (statusCode == 401) {
                    Result.failure(Exception("Tu sesión expiró, inicia sesión otra vez"))
                } else if (statusCode == 400) {
                    Result.failure(Exception("Revisa la configuración"))
                } else if (statusCode == 404) {
                    Result.failure(Exception("Servicio no disponible"))
                } else {
                    Result.failure(Exception("Error al obtener estadísticas ($statusCode)"))
                }
            } catch (_: Exception) {
                Result.failure(Exception("No hay conexión"))
            } finally {
                connection?.disconnect()
            }
        }
    }

    suspend fun getCharacters(token: String): Result<List<GameCharacter>> {
        return withContext(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                val url = URL("${ApiConfig.BASE_URL}/store/game/characters")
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
                    val charactersList = mutableListOf<GameCharacter>()

                    if (jsonResponse.has("characters") && !jsonResponse.isNull("characters")) {
                        val array = jsonResponse.getJSONArray("characters")
                        for (i in 0 until array.length()) {
                            val obj = array.getJSONObject(i)
                            val code = obj.optString("code", "")
                            val name = obj.optString("name", "Desconocido")
                            val description = if (obj.isNull("description")) null else obj.optString("description")
                            val abilityName = obj.optString("ability_name", "")
                            val abilityDescription = obj.optString("ability_description", "")
                            val unlocked = obj.optBoolean("unlocked", false)
                            val equipped = obj.optBoolean("equipped", false)

                            charactersList.add(
                                GameCharacter(
                                    code = code,
                                    name = name,
                                    description = if (description.isNullOrBlank()) null else description,
                                    abilityName = abilityName,
                                    abilityDescription = abilityDescription,
                                    unlocked = unlocked,
                                    equipped = equipped,
                                ),
                            )
                        }
                    }
                    Result.success(charactersList)
                } else if (statusCode == 401) {
                    Result.failure(Exception("Tu sesión expiró, inicia sesión otra vez"))
                } else if (statusCode == 400) {
                    Result.failure(Exception("Revisa la configuración"))
                } else if (statusCode == 404) {
                    Result.failure(Exception("Servicio no disponible"))
                } else {
                    Result.failure(Exception("Error al obtener personajes ($statusCode)"))
                }
            } catch (_: Exception) {
                Result.failure(Exception("No hay conexión"))
            } finally {
                connection?.disconnect()
            }
        }
    }

    suspend fun equipCharacter(token: String, code: String): Result<String> {
        return withContext(Dispatchers.IO) {
            var connection: HttpURLConnection? = null
            try {
                val url = URL("${ApiConfig.BASE_URL}/store/game/characters/equip")
                connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "POST"
                connection.setRequestProperty("Content-Type", "application/json")
                connection.setRequestProperty("Accept", "application/json")
                connection.setRequestProperty("Authorization", "Bearer $token")
                connection.connectTimeout = 10000
                connection.readTimeout = 10000

                val publishableKey = ApiConfig.PUBLISHABLE_KEY
                if (publishableKey.isNotBlank() && publishableKey != "PEGAR_AQUI") {
                    connection.setRequestProperty("x-publishable-api-key", publishableKey)
                }

                connection.doOutput = true
                val body = JSONObject()
                body.put("character_code", code)

                connection.outputStream.use { os ->
                    os.write(body.toString().toByteArray(Charsets.UTF_8))
                }

                val statusCode = connection.responseCode

                if (statusCode == HttpURLConnection.HTTP_OK) {
                    val response = connection.inputStream.bufferedReader().use { it.readText() }
                    val jsonResponse = JSONObject(response)
                    val equippedCode = jsonResponse.optString("equipped_character", code)
                    Result.success(equippedCode)
                } else if (statusCode == 401) {
                    Result.failure(Exception("Tu sesión expiró, inicia sesión otra vez"))
                } else if (statusCode == 400) {
                    Result.failure(Exception("Ese personaje no está disponible para ti"))
                } else if (statusCode == 404) {
                    Result.failure(Exception("Personaje no encontrado"))
                } else {
                    Result.failure(Exception("Error al equipar personaje ($statusCode)"))
                }
            } catch (_: Exception) {
                Result.failure(Exception("No hay conexión"))
            } finally {
                connection?.disconnect()
            }
        }
    }
}
