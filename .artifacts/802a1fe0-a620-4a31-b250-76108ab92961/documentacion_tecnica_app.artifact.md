# Documentación Técnica y Funcional: Aplicación Móvil "Bolillo VS Zombis"

## 1. Descripción de la Aplicación
**Nombre del Proyecto:** Bolillo VS Zombis - Companion App
**Plataforma:** Android
**Descripción:**
La aplicación móvil de *Bolillo VS Zombis* es la herramienta oficial de acompañamiento (Companion App) para el videojuego de plataformas pixel-art del mismo nombre.

### Objetivo
Proporcionar a los jugadores una plataforma centralizada y accesible desde sus dispositivos móviles donde puedan gestionar su perfil de usuario, seguir sus estadísticas de juego en tiempo real (zombis eliminados, partidas jugadas, récords de puntuación y tiempo acumulado), gestionar su inventario de personajes/skins desbloqueados y explorar el catálogo de la tienda del videojuego.

### Problema que resuelve
Resuelve la desconexión que suele existir entre el tiempo de juego en PC/plataformas y el ecosistema web del juego. Permite a los jugadores visualizar sus logros, equipar a sus personajes y preparar su inventario desde cualquier lugar de forma rápida, segura e interactiva.

---

## 2. Tecnologías Utilizadas

| Categoría | Tecnología / Herramienta | Descripción / Rol |
| :--- | :--- | :--- |
| **Lenguaje de Programación** | **Kotlin (v2.0)** | Lenguaje oficial de desarrollo recomendado por Google. |
| **Framework de Interfaz** | **Jetpack Compose** | Toolkit moderno e imperativo/declarativo para la creación de interfaces nativas. |
| **Diseño y Estilos** | **Material Design 3 (M3)** | Sistema de diseño adaptado con paleta de colores y tipografía pixel-art personalizada. |
| **Arquitectura** | **MVVM (Model-View-ViewModel)** | Arquitectura limpia que separa la interfaz (`View`), el estado/lógica (`ViewModel`) y los datos (`Repository`). |
| **Manejo de Estado** | **StateFlow / State** | Flujos reactivos de datos unidireccionales (Unidirectional Data Flow - UDF). |
| **Concurrencia** | **Kotlin Coroutines** | Gestión asíncrona de hilo de fondo (`Dispatchers.IO`) para llamadas HTTP sin bloquear la UI. |
| **Red y Conexión** | **HttpURLConnection** & **org.json** | Cliente HTTP ligero y nativo de Java/Android para consumo de APIs REST con JSON. |
| **Persistencia Local** | **SharedPreferences** | Almacenamiento clave-valor nativo para recordar preferencias del usuario (Tema Claro/Oscuro). |
| **Herramientas de Entorno** | **Android Studio & Gradle** | Entorno de desarrollo oficial y gestor de dependencias (Kotlin DSL). |

---

## 3. Requerimientos Funcionales

* **RF01 - Autenticación de Usuario:** Permitir el inicio de sesión con correo electrónico y contraseña registrados en el sistema central.
* **RF02 - Perfil del Jugador:** Consultar e identificar los datos del usuario autenticado (nombre y correo) para saludar al jugador de forma personalizada.
* **RF03 - Visualización de Estadísticas en Tiempo Real:** Cargar desde el backend las métricas de juego del usuario:
  * Total de zombis eliminados.
  * Total de partidas jugadas (runs).
  * Récord personal (máximo de zombis eliminados en una sola partida).
  * Tiempo total acumulado de juego (convertido dinámicamente a horas/minutos).
* **RF04 - Gestión de Mochila (Inventario):** Visualizar los personajes que el usuario ha desbloqueado en su cuenta, mostrando su nombre, habilidad y el personaje actualmente equipado.
* **RF05 - Equipamiento de Personajes:** Permitir equipar cualquier personaje desbloqueado enviando la actualización directamente al backend.
* **RF06 - Catálogo de Tienda:** Mostrar el catálogo completo de personajes del juego, identificando claramente cuáles están bloqueados y cuáles ya están en la mochila del jugador, e informando que las compras se realizan en la tienda web.
* **RF07 - Alternancia de Tema (Modo Oscuro / Modo Claro):** Proporcionar un interruptor en la sección de Configuración para cambiar la apariencia de la app entre el Tema Oscuro (predeterminado) y el Tema Claro.
* **RF08 - Persistencia de Preferencias de Interfaz:** Guardar la elección del tema claro/oscuro localmente en el dispositivo para recordarla en futuros inicios de la app.
* **RF09 - Navegación Intuitiva:** Implementar un menú lateral de navegación (*ModalNavigationDrawer*) y una barra de navegación inferior (*NavigationBar*) para el desplazamiento fluido entre secciones.
* **RF10 - Cierre de Sesión Seguro:** Permitir al usuario cerrar sesión, eliminando las credenciales temporales en memoria y reseteando la navegación al inicio.

---

## 4. Requerimientos No Funcionales

* **RNF01 - Seguridad de Credenciales:** Los tokens de autenticación se almacenan estrictamente en la memoria RAM durante la sesión activa y no se guardan en almacenamiento local ni se registran en los logs del sistema.
* **RNF02 - Rendimiento y Rapidez:** Todas las peticiones a la red se ejecutan en hilos secundarios de trabajo (`Dispatchers.IO`), garantizando que la interfaz no sufra congelamientos (lags).
* **RNF03 - Fidelidad Estética Pixel-Art:** Renderizado gráfico adaptado mediante `FilterQuality.None` para preservar el diseño nítido de los assets tipo píxel.
* **RNF04 - Disponibilidad y Tolerancia a Fallos:** Manejo explícito de estados de carga (`CARGANDO...`), errores de conexión o sesión expirada (HTTP 401) con opciones de reintento en pantalla.
* **RNF05 - Compatibilidad:** Sostener soporte para dispositivos Android desde la versión 10.0 (API 29) hasta las versiones más recientes con soporte *Edge-to-Edge*.

---

## 5. Mockups y Guía de Diseño

El diseño de la aplicación se basó en el universo visual de *Bolillo VS Zombis*:
* **Paleta Noche/Apocalíptica (Tema Oscuro):** Fondo Azul-Morado (`#14102F`), Superficies Índigo (`#2A2347`), Verde Verde-Baba Zombi (`#7CC635`), Naranja Atardecer (`#F29A2E`), Crema Bolillo (`#FFE3A3`) y Borde Óxido (`#C98A3B`).
* **Paleta Diurna/Crema (Tema Claro):** Fondo Crema (`#F4ECD8`), Superficies Crema Oscuro (`#E9DDBD`), Verde Bosque (`#356B10`) y Naranja Quemado (`#9A4A00`).
* **Tipografía:** Tipografía retro estilo píxel (`pixel_font.ttf`) en encabezados, títulos y botones.

---

## 6. Módulos y Pantallas de la Aplicación

1. **Pantalla de Inicio de Sesión (`LoginScreen`):**
   * Muestra la portada ilustrada del videojuego con un degradado que se integra al fondo.
   * Campos de texto personalizados para ingresar correo y contraseña con opción de ocultar/mostrar texto.
   * Botón estilizado `GameButton` con estados interactivos.

2. **Pantalla Principal - Tablero de Estadísticas (`MainScreen`):**
   * Saludo personalizado ("HOLA, [NOMBRE]").
   * Rejilla de tarjetas (`GameCard`) con las métricas en tiempo real: ZOMBIS, PARTIDAS, RÉCORD y TIEMPO JUGADO.
   * Manejo de estados de Carga (`CARGANDO...`) y Error con botón `REINTENTAR`.

3. **Mochila de Personajes (`ItemsScreen`):**
   * Tarjeta superior indicando el personaje equipado actualmente.
   * Grilla de 2 columnas con las tarjetas de los personajes desbloqueados (`CharacterCard`).
   * Botón interactivo para cambiar de personaje equipado en tiempo real (`EQUIPAR` / `EQUIPANDO...` / `EQUIPADO`).

4. **Tienda de Personajes (`StoreScreen`):**
   * Tarjeta informativa indicando que los nuevos personajes se desbloquean en el portal web, con botón `ACTUALIZAR`.
   * Muestra el catálogo con estados claro: `BLOQUEADO` o `EN MI MOCHILA`.

5. **Configuración (`SettingsScreen`):**
   * Secciones de Apariencia (con el interruptor de Modo Oscuro/Claro), Sonido y Controles.

6. **Noticias (`NewsScreen`):**
   * Módulo informativo con anuncios y novedades del juego.

7. **Ayuda y Soporte (`HelpScreen`):**
   * Preguntas frecuentes en formato de tarjetas colapsables/desplegables (`FaqCard`) con respuestas completas sobre el uso del juego y la cuenta.

---

## 7. Conexión con el Proyecto y Arquitectura Backend

La aplicación móvil forma parte del ecosistema integral del proyecto *Bolillo VS Zombis*, compuesto por:
1. **Videojuego para PC (Motor de Juego)**: Donde se generan las partidas y se registran los puntajes.
2. **Servidor Backend (Medusa v2 en Railway)**: API REST centralizada conectada a una base de datos PostgreSQL en Supabase.
3. **Tienda Web**: Portal donde los jugadores gestionan compras.
4. **App Móvil (Android)**: Cliente de consulta y gestión del jugador.

### Endpoints Consumidos por la App Móvil:
* `POST /auth/customer/emailpass`: Autenticación del usuario y generación del token JWT.
* `GET /store/customers/me`: Obtención del perfil del cliente (nombre, apellido, correo).
* `GET /store/game/profile`: Consulta de estadísticas del jugador (partidas, zombis, récord, tiempo).
* `GET /store/game/characters`: Consulta del catálogo de personajes y estado de desbloqueos.
* `POST /store/game/characters/equip`: Notificación al backend para equipar un personaje seleccionado.

*Todas las solicitudes autenticadas envían las cabeceras `Authorization: Bearer <token>` y `x-publishable-api-key`.*

---

## 8. Pruebas Realizadas y Resultados

* **Prueba de Autenticación:** Se evaluó el ingreso con credenciales válidas e inválidas. Los errores (credenciales incorrectas, campos vacíos, falta de arroba) son atrapados correctamente y mostrados en pantalla con mensajes comprensibles.
* **Prueba de Expiración de Sesión (401):** Se simuló la invalidez del token. La app responde redirigiendo al Login de forma limpia y eliminando los datos temporales de la memoria.
* **Prueba de Rendimiento de Red:** Se testeo la app en condiciones con y sin conexión. En ausencia de internet, la app muestra tarjetas de error con opción a reintentar sin congelar la aplicación.
* **Prueba de Equipamiento:** Cambiar el personaje equipado en la app actualiza la base de datos de Medusa y refleja el cambio inmediatamente en la interfaz de usuario.
* **Prueba de Persistencia de Interfaz:** Se probó activar/desactivar el modo oscuro, cerrar la app de tareas recientes y volver a abrirla; el estado del tema persistió correctamente mediante `SharedPreferences`.
