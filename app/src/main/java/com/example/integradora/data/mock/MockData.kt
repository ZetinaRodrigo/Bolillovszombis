package com.example.integradora.data.mock

data class StoreItem(
    val id: String,
    val title: String,
    val description: String,
    val price: Int,
    val category: String,
)

data class NewsItem(
    val id: String,
    val title: String,
    val date: String,
    val content: String,
)

data class InventoryItem(
    val id: String,
    val title: String,
    val description: String,
    val isEquipped: Boolean,
)

data class ConsumableItem(
    val id: String,
    val title: String,
    val description: String,
    val quantity: Int,
)

data class UserProfile(
    val username: String,
    val level: Int,
    val levelTitle: String,
)

data class PlayerStats(
    val zombiesKilled: Int,
    val highScore: Int,
    val totalPlayTime: String,
    val gamesPlayed: Int,
)

object MockData {
    val userProfile = UserProfile(
        username = "BolilloSurvivor_99",
        level = 15,
        levelTitle = "Superviviente Experimentado",
    )

    val playerStats = PlayerStats(
        zombiesKilled = 1420,
        highScore = 25400,
        totalPlayTime = "12h 45m",
        gamesPlayed = 84,
    )

    val storeItems = listOf(
        StoreItem(
            id = "store_1",
            title = "Skin: Bolillo Armado",
            description = "Apariencia de alta resistencia blindada para sobrevivir a oleadas de zombis.",
            price = 500,
            category = "Skins",
        ),
        StoreItem(
            id = "store_2",
            title = "Skin: Bolillo Tostado",
            description = "Estilo crujiente con efectos de fuego al saltar sobre plataformas.",
            price = 300,
            category = "Skins",
        ),
        StoreItem(
            id = "store_3",
            title = "Skin: Bolillo Neón",
            description = "Apariencia futurista brillante para destacar en mapas nocturnos.",
            price = 450,
            category = "Skins",
        ),
        StoreItem(
            id = "store_4",
            title = "Potenciador: Mermelada Curativa",
            description = "Recupera 50% de vida instantáneamente en medio de la batalla.",
            price = 150,
            category = "Consumibles",
        ),
        StoreItem(
            id = "store_5",
            title = "Potenciador: Mantequilla Veloz",
            description = "Aumenta la velocidad de movimiento un 30% por 20 segundos.",
            price = 200,
            category = "Consumibles",
        ),
    )

    val newsItems = listOf(
        NewsItem(
            id = "news_1",
            title = "¡Nuevo Evento: Noche de Zombis Gigantes!",
            date = "10 de Marzo, 2026",
            content = "Sobrevive a las hordas especiales este fin de semana y gana el doble de monedas para la tienda.",
        ),
        NewsItem(
            id = "news_2",
            title = "Notas del Parche v1.2",
            date = "2 de Marzo, 2026",
            content = "Se ajustó el balance de salto en las plataformas y se agregaron nuevas animaciones a la skin 'Bolillo Armado'.",
        ),
        NewsItem(
            id = "news_3",
            title = "Próximamente: Modo Cooperativo 2 Jugadores",
            date = "20 de Febrero, 2026",
            content = "Estamos preparando el nuevo modo multijugador local y en línea para combatir zombis en equipo.",
        ),
    )

    val inventorySkins = listOf(
        InventoryItem(
            id = "skin_1",
            title = "Skin: Bolillo Clásico",
            description = "El aspecto tradicional del héroe panadero original.",
            isEquipped = true,
        ),
        InventoryItem(
            id = "skin_2",
            title = "Skin: Bolillo Armado",
            description = "Traje blindado listo para equipar en el vestidor.",
            isEquipped = false,
        ),
        InventoryItem(
            id = "skin_3",
            title = "Skin: Bolillo Tostado",
            description = "Estilo crujiente con efectos de fuego en las plataformas.",
            isEquipped = false,
        ),
    )

    val consumables = listOf(
        ConsumableItem(
            id = "cons_1",
            title = "Mermelada Curativa",
            description = "Recupera vida automáticamente al caer por debajo del 20% en partida.",
            quantity = 3,
        ),
        ConsumableItem(
            id = "cons_2",
            title = "Mantequilla Veloz",
            description = "Aumenta la velocidad de movimiento un 30% en momentos críticos.",
            quantity = 5,
        ),
    )
}
