package com.example.integradora.presentation.navigation

sealed class AppScreen {
    object Login : AppScreen()
    object Main : AppScreen()
    object Store : AppScreen()
    object Items : AppScreen()
    object Settings : AppScreen()
    object News : AppScreen()
    object Help : AppScreen()
}
