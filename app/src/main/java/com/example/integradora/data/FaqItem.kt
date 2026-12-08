package com.example.integradora.data

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String,
)

fun fakeFaqs(): List<FaqItem> {
    return listOf(
        FaqItem(
            id = "faq_1",
            question = "¿CÓMO INICIO SESIÓN?",
            answer = "Escribe tu correo y contraseña registrados en la tienda web de Bolillo VS Zombis y presiona el botón INICIAR SESIÓN.",
        ),
        FaqItem(
            id = "faq_2",
            question = "¿CÓMO COMPRO UNA SKIN?",
            answer = "Ve a la sección TIENDA desde el menú inferior o lateral, selecciona la skin que más te guste y presiona COMPRAR si tienes suficientes monedas acumuladas.",
        ),
        FaqItem(
            id = "faq_3",
            question = "¿CÓMO EQUIPO UNA SKIN?",
            answer = "Abre el menú lateral presionando el botón de hamburguesa arriba a la izquierda, entra a MOCHILA y presiona EQUIPAR en cualquier aspecto que tengas en propiedad.",
        ),
        FaqItem(
            id = "faq_4",
            question = "¿OLVIDÉ MI CONTRASEÑA?",
            answer = "Si no recuerdas tus credenciales de acceso, puedes restablecerlas directamente a través del portal oficial del juego desde tu navegador web.",
        ),
        FaqItem(
            id = "faq_5",
            question = "¿CÓMO REPORTO UN ERROR?",
            answer = "Si encuentras algún fallo técnico o un comportamiento extraño en las plataformas durante tus partidas de supervivencia contra los zombis, puedes escribirnos detallando el problema.",
        ),
        FaqItem(
            id = "faq_6",
            question = "¿CÓMO CONSIGO MÁS MONEDAS?",
            answer = "Sobrevive a las oleadas de zombis en el juego de plataformas, elimina enemigos especiales y completa eventos de fin de semana para ganar monedas dobles e intercambiarlas en la tienda por aspectos exclusivos.",
        ),
    )
}
