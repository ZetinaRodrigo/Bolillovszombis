package com.example.integradora.data

data class PlayerStats(
    val playerName: String,
    val level: Int,
    val levelProgress: Float,
    val zombiesDefeated: Int,
    val coins: Int,
    val gamesPlayed: Int,
    val bestScore: Int,
    val hoursPlayed: Int,
)

fun fakePlayerStats(): PlayerStats {
    return PlayerStats(
        playerName = "Sobreviviente",
        level = 12,
        levelProgress = 0.68f,
        zombiesDefeated = 1284,
        coins = 350,
        gamesPlayed = 84,
        bestScore = 25400,
        hoursPlayed = 12,
    )
}
