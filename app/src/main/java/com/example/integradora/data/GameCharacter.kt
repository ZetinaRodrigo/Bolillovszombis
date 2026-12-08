package com.example.integradora.data

data class GameCharacter(
    val code: String,
    val name: String,
    val description: String?,
    val abilityName: String,
    val abilityDescription: String,
    val unlocked: Boolean,
    val equipped: Boolean,
)
