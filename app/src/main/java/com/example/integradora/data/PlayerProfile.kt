package com.example.integradora.data

data class PlayerProfile(
    val totalRuns: Int = 0,
    val totalZombiesKilled: Int = 0,
    val bestRun: Int = 0,
    val totalPlaytimeSeconds: Int = 0,
    val equippedCharacter: String? = null,
    val ownedCharacters: List<String> = emptyList(),
)
