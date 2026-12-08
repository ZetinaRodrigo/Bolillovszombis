package com.example.integradora.data

enum class SkinRarity {
    COMMON,
    RARE,
    EPIC,
}

data class SkinItem(
    val id: String,
    val name: String,
    val price: Int,
    val rarity: SkinRarity,
    val isOwned: Boolean = false,
    val isNew: Boolean = false,
)

fun fakeSkins(): List<SkinItem> {
    return listOf(
        SkinItem(
            id = "skin_1",
            name = "Bolillo Clásico",
            price = 0,
            rarity = SkinRarity.COMMON,
            isOwned = true,
            isNew = false,
        ),
        SkinItem(
            id = "skin_2",
            name = "Bolillero",
            price = 300,
            rarity = SkinRarity.COMMON,
            isOwned = true,
            isNew = false,
        ),
        SkinItem(
            id = "skin_3",
            name = "Tianguista",
            price = 400,
            rarity = SkinRarity.COMMON,
            isOwned = true,
            isNew = true,
        ),
        SkinItem(
            id = "skin_4",
            name = "Luchador de Arrabal",
            price = 750,
            rarity = SkinRarity.RARE,
            isOwned = false,
            isNew = false,
        ),
        SkinItem(
            id = "skin_5",
            name = "Tlacoyo Vengador",
            price = 800,
            rarity = SkinRarity.RARE,
            isOwned = false,
            isNew = false,
        ),
        SkinItem(
            id = "skin_6",
            name = "Mariachi Zombi",
            price = 1500,
            rarity = SkinRarity.EPIC,
            isOwned = false,
            isNew = true,
        ),
        SkinItem(
            id = "skin_7",
            name = "Chupacabras Callejero",
            price = 2000,
            rarity = SkinRarity.EPIC,
            isOwned = false,
            isNew = false,
        ),
        SkinItem(
            id = "skin_8",
            name = "Bolillo Legendario de las Alturas Apocalípticas",
            price = 2500,
            rarity = SkinRarity.EPIC,
            isOwned = false,
            isNew = false,
        ),
    )
}
