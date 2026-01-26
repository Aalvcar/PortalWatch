📺 PortalWatch – Rick & Morty Episode Tracker

PortalWatch es una aplicación Android desarrollada en Kotlin que permite a los usuarios llevar un seguimiento de los episodios vistos de la serie Rick and Morty, consultando su progreso de visualización de forma visual y sincronizada en la nube.

La aplicación consume datos en tiempo real desde la API oficial de Rick and Morty y utiliza Firebase para gestionar la autenticación y el almacenamiento del progreso de cada usuario.

🎯 Objetivo del proyecto

Desarrollar una aplicación móvil moderna que combine:

Consumo de APIs REST

Persistencia de datos en la nube

Arquitectura Android basada en MVVM

Visualización de estadísticas de usuario

Todo ello aplicado a un caso real: el seguimiento de episodios de una serie.

✨ Funcionalidades principales
🔐 Autenticación de usuarios

Los usuarios pueden registrarse e iniciar sesión mediante Firebase Authentication, permitiendo que cada persona tenga su propio progreso guardado.

🌐 Consumo de API oficial

La app realiza peticiones HTTP a la Rick and Morty API para obtener el listado completo de episodios, incluyendo:

Nombre del episodio

Código (SxxExx)

Fecha de emisión

📋 Listado dinámico de episodios

Los episodios se muestran en un RecyclerView, permitiendo una navegación fluida y eficiente incluso con grandes volúmenes de datos.

🎯 Filtro de visualización

El usuario puede filtrar la lista para ver:

Todos los episodios

Solo los episodios marcados como vistos


✅ Marcado de episodios como vistos

Los episodios seleccionados se guardan como vistos en Cloud Firestore, asociados a la cuenta del usuario.


🔄 Sincronización en la nube

El progreso se recupera automáticamente al iniciar sesión, manteniendo la información consistente entre dispositivos.


📊 Estadísticas de progreso

La app muestra el avance del usuario mediante:

Contador: “Has visto X de Y episodios”

Porcentaje de progreso completado

Gráfica circular que representa episodios vistos vs no vistos


⚙️ Ajustes de usuario

Preferencias locales almacenadas con SharedPreferences.

Implementación de modo oscuro, y soporte para 3 idiomas; inglés, francés y español.


🧱 Arquitectura y tecnologías
Categoría	Tecnología
Lenguaje	Kotlin
Arquitectura	MVVM (ViewModel + LiveData)
Backend	Firebase Authentication + Cloud Firestore
API REST	Retrofit
Interfaz	Material Design Components
Listados	RecyclerView
Navegación	Navigation Component
Persistencia local	SharedPreferences
Gráficas	HoloGraph Pie Chart Library


🧠 Retos técnicos abordados

Sincronización de datos remotos (API) con datos del usuario en Firestore

Gestión del estado de UI con LiveData

Prevención de errores de reciclado en RecyclerView

Internacionalización de textos

Representación gráfica de datos en tiempo real


🚀 Instalación y ejecución

Abrir el proyecto en Android Studio y ejecutar en un emulador o dispositivo físico.

Proximamente se añadira al app store de Google.

👨‍💻 Autor

Desarrollado por Antonio Álvarez Cárdenas
Proyecto académico, IES. Aguadulce 25/26 – Desarrollo de Aplicaciones Multiplataforma, PMDM


🔃 Próximas mejoras y actualizaciones

En futuras actualizaciones se contemplan las siguientes mejoras:

Hacerla multi-serie, que se pueda usar para más series, juego de tronos, breaking bad, dragon ball, ataque a los titanes, supernatural... (si soy un friki, que le vamos ha hacer)
Soporte para más idiomas: catalán (peloteo a la profe), portugués, gallego, aleman...
Hacer un fragment para cada personaje, que se acceda al hacer clic en el cardview del personaje.
Hacer un una funcionalidad de opiniones sobre el capítulo, que los usuarios puedan valorarlo y compartir opiniones.


Gracias por leer!!
Espero que disfruten de la App.
