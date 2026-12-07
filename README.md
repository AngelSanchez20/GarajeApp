 <div align="center">

# 🚗 GarajeApp — Android 2.º DAM · Versión 3

*Aplicación Android para la gestión de vehículos, desarrollada en Kotlin. Integra almacenamiento local con Room, consultas a Wikipedia REST API y autenticación de usuarios mediante Firebase.*

![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=for-the-badge&logo=android-studio&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Room](https://img.shields.io/badge/Room-4285F4?style=for-the-badge&logo=android&logoColor=white)
![Retrofit](https://img.shields.io/badge/Retrofit-009688?style=for-the-badge&logo=android&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Versión](https://img.shields.io/badge/Versión-3-blue?style=for-the-badge)

</div>

---

## 📋 Tabla de contenidos

- [📖 Acerca del proyecto](#-acerca-del-proyecto)
- [🔐 Firebase Authentication y Cloud Firestore](#-firebase-authentication-y-cloud-firestore)
- [🌐 API pública utilizada](#-api-pública-utilizada)
- [📱 Características](#-características)
- [✅ Cumplimiento de los hitos](#-cumplimiento-de-los-hitos)
- [🛠️ Tecnologías y herramientas](#️-tecnologías-y-herramientas)
- [📂 Estructura del proyecto](#-estructura-del-proyecto)
- [🚀 Cómo ejecutar el proyecto](#-cómo-ejecutar-el-proyecto)

---

## 📖 Acerca del proyecto

**GarajeApp — Versión 3** es una aplicación Android desarrollada en Kotlin para la asignatura de Programación Multimedia y Dispositivos Móviles de 2.º de Desarrollo de Aplicaciones Multiplataforma (DAM).

Esta versión amplía la aplicación de gestión de vehículos incorporando un sistema de autenticación de usuarios mediante Firebase. De esta forma, cada usuario puede registrarse con su nombre, correo electrónico y contraseña, e iniciar sesión para acceder a la aplicación.

La aplicación mantiene las funcionalidades anteriores, como el registro y almacenamiento de vehículos, la gestión de fotografías, la geolocalización GPS, la reproducción de sonidos de motor y la consulta de información de marcas mediante Wikipedia REST API.

Como nueva funcionalidad, incorpora Firebase Authentication para gestionar las cuentas de usuario y Cloud Firestore para almacenar los perfiles en la nube. También incluye un saludo personalizado y la posibilidad de cerrar sesión de forma segura.

## 🔐 Firebase Authentication y Cloud Firestore

La Versión 3 incorpora Firebase como servicio de autenticación y almacenamiento de perfiles de usuario.

### Firebase Authentication

Se utiliza Firebase Authentication para gestionar el registro y el inicio de sesión mediante correo electrónico y contraseña.

- **Registro:** permite crear una nueva cuenta mediante nombre, correo electrónico y contraseña.
- **Inicio de sesión:** comprueba las credenciales mediante Firebase Authentication.
- **Sesión persistente:** al cerrar y volver a abrir la aplicación, se mantiene la sesión del usuario.
- **Cierre de sesión:** permite salir de la cuenta y volver a la pantalla de inicio de sesión.
- **Control de acceso:** si no existe una sesión activa, la aplicación redirige al usuario a la pantalla de Login.

### Cloud Firestore

Se utiliza Cloud Firestore para almacenar los perfiles de los usuarios registrados.

Los datos se guardan en la colección `usuarios`, utilizando el UID de Firebase Authentication como identificador de cada documento:

`usuarios/{uid}`

Cada documento contiene los siguientes campos:

| Campo | Descripción |
|---|---|
| `nombre` | Nombre del usuario registrado. |
| `email` | Correo electrónico de la cuenta. |
| `fechaRegistro` | Fecha y hora de creación del perfil. |

**Importante:** las contraseñas no se almacenan en Firestore. Su gestión corresponde exclusivamente a Firebase Authentication.

### Seguridad de los datos

Se han configurado reglas de seguridad en Cloud Firestore para que cada usuario autenticado únicamente pueda leer y modificar su propio documento.

De esta manera, se evita que un usuario pueda acceder al perfil de otra cuenta.

### Flujo de autenticación

1. Al abrir la aplicación, se comprueba si existe una sesión activa.
2. Si no existe una sesión, se muestra la pantalla de inicio de sesión.
3. El usuario puede iniciar sesión o acceder al formulario de registro.
4. Al registrarse correctamente, se crea la cuenta en Firebase Authentication y se guarda su perfil en Firestore.
5. Una vez autenticado, se accede a la pantalla principal y aparece un saludo personalizado.
6. Al cerrar sesión, se elimina la sesión activa y se vuelve a Login, impidiendo regresar a la pantalla principal mediante el botón Atrás.

## 🌐 API pública utilizada

- **Nombre:** Wikipedia REST API.
- **Dirección web:** [https://es.wikipedia.org/](https://es.wikipedia.org/)
- **Endpoint:** `https://es.wikipedia.org/api/rest_v1/page/summary/{title}`
- **Acceso:** Público y gratuito, sin necesidad de clave API ni registro.
- **Tipo de comunicación:** HTTP/REST.
- **Formato de respuesta:** JSON.

### Finalidad dentro de GarajeApp

La API se utiliza para obtener información descriptiva sobre la marca del vehículo que el usuario ha registrado.

Al acceder a la pantalla de detalle de un coche, la aplicación realiza una consulta a Wikipedia utilizando el nombre de su marca. La respuesta puede incluir:

- Título de la página correspondiente.
- Descripción o resumen de la marca.
- URL de una imagen representativa, cuando está disponible.

La información obtenida se almacena en Room para poder consultarla posteriormente sin conexión a Internet.

**Importante:** la API proporciona información general sobre la marca, no una ficha técnica específica de cada modelo o motorización.

## 📱 Características

- **Registro de usuarios:** creación de cuentas mediante correo electrónico y contraseña con Firebase Authentication.
- **Inicio de sesión:** autenticación de usuarios registrados.
- **Sesión persistente:** acceso directo a la aplicación cuando existe una sesión activa.
- **Perfil de usuario:** almacenamiento del nombre, correo electrónico y fecha de registro en Cloud Firestore.
- **Saludo personalizado:** muestra el nombre del usuario que ha iniciado sesión.
- **Cierre de sesión:** permite cerrar la sesión y volver a la pantalla de Login.
- **Seguridad:** reglas de Firestore para restringir el acceso a cada perfil según el UID del usuario autenticado.
- **Gestión de vehículos:** registro, consulta y eliminación de coches mediante una base de datos local Room.
- **Listado de vehículos:** visualización de los coches almacenados mediante `RecyclerView`.
- **Eliminación desde el listado:** posibilidad de borrar vehículos directamente desde su fila correspondiente.
- **Fotografías:** captura de imágenes con la cámara y selección desde la galería.
- **Geolocalización GPS:** obtención y almacenamiento de las coordenadas de ubicación del vehículo.
- **Consulta online:** obtención de información descriptiva de las marcas mediante Wikipedia REST API.
- **Caché local:** almacenamiento de los resultados de las consultas online en Room.
- **Modo sin conexión:** recuperación de información previamente guardada cuando no hay conexión a Internet.
- **Gestión de estados:** indicador de carga durante las consultas y mensajes informativos cuando se producen errores o no existen datos disponibles.
- **Detalle del vehículo:** visualización de los datos del coche, fotografía, ubicación GPS e información online de su marca.
- **Sonidos de motor:** reproducción de sonidos según la categoría del vehículo: utilitario, deportivo o superdeportivo.

## ✅ Cumplimiento de los hitos

| Hito | Requisitos de la actividad | Implementación |
|---|---|---|
| **Versión 1 · Gestión de vehículos** | Registro, almacenamiento y consulta de vehículos, fotografías y ubicación. | Room, `Vehiculo`, `VehiculoDao`, `AppDatabase`, cámara, galería y GPS. |
| **Versión 2 · Conexión a Internet** | Conexión a una API pública, interpretación de JSON, almacenamiento local y modo sin conexión. | `RetrofitClient`, `WikipediaApiService`, `WikiSummaryResponse`, `WikipediaRepository`, `MarcaInfo` y `MarcaInfoDao`. |
| **Versión 2 · Arquitectura y mejora propia** | Incorporar ViewModel y Repository, separar responsabilidades y añadir una funcionalidad propia. | `DetalleViewModel` y `WikipediaRepository`, manteniendo las funcionalidades anteriores. |
| **Versión 3 · Autenticación** | Registro e inicio de sesión mediante Firebase Authentication. | `RegistroActivity` y `LoginActivity`, con validación de campos y gestión de cuentas. |
| **Versión 3 · Perfiles en la nube** | Guardar los datos del usuario en Cloud Firestore. | Colección `usuarios`, documentos identificados mediante el UID y campos `nombre`, `email` y `fechaRegistro`. |
| **Versión 3 · Sesión y seguridad** | Comprobar la sesión, mostrar un saludo personalizado y permitir cerrar sesión de forma segura. | Control de sesión en `MainActivity`, saludo personalizado, `signOut()` y reglas de seguridad de Firestore. |

## 🛠️ Tecnologías y herramientas

| Tecnología | Utilización |
|---|---|
| **Kotlin** | Lenguaje principal de programación. |
| **Android Studio** | Entorno de desarrollo. |
| **XML** | Diseño de las interfaces de usuario. |
| **Firebase Authentication** | Registro, inicio de sesión y gestión de usuarios. |
| **Cloud Firestore** | Almacenamiento de perfiles de usuario en la nube. |
| **Firebase Security Rules** | Control de acceso a los documentos de cada usuario. |
| **Room** | Almacenamiento local de vehículos e información de marcas. |
| **Retrofit** | Realización de peticiones HTTP a Wikipedia. |
| **Gson** | Interpretación de las respuestas JSON. |
| **OkHttp** | Cliente HTTP utilizado por Retrofit. |
| **Corrutinas Kotlin** | Ejecución de operaciones asíncronas. |
| **ViewModel** | Gestión de los datos y estados de la pantalla de detalle. |
| **Repository** | Gestión del acceso a la API y a la base de datos local. |
| **RecyclerView** | Visualización del listado de vehículos. |
| **MediaPlayer** | Reproducción de sonidos de motor. |
| **Picasso** | Dependencia incluida para la gestión de imágenes. |
| **Gradle Kotlin DSL** | Configuración de dependencias y complementos del proyecto. |

---

## 📂 Estructura del proyecto

El código fuente principal se encuentra en:

`app/src/main/java/com/example/garajeapp/`

Los diseños de las interfaces están ubicados en:

`app/src/main/res/layout/`

```text
GarajeApp/
│
└── app/
    │
    ├── build.gradle.kts
    ├── google-services.json
    │
    └── src/
        └── main/
            │
            ├── AndroidManifest.xml
            │
            ├── java/
            │   └── com/example/garajeapp/
            │       │
            │       ├── AppDatabase.kt
            │       │
            │       ├── Coche.kt
            │       ├── Garaje.kt
            │       ├── Vehiculo.kt
            │       ├── VehiculoDao.kt
            │       │
            │       ├── MainActivity.kt
            │       ├── ListaActivity.kt
            │       ├── DetalleActivity.kt
            │       ├── CocheAdapter.kt
            │       │
            │       ├── LoginActivity.kt
            │       ├── RegistroActivity.kt
            │       │
            │       ├── Fotos.kt
            │       │
            │       ├── MarcaInfo.kt
            │       ├── MarcaInfoDao.kt
            │       │
            │       ├── RetrofitClient.kt
            │       ├── WikipediaApiService.kt
            │       ├── WikiSummaryResponse.kt
            │       ├── WikipediaResult.kt
            │       ├── WikipediaRepository.kt
            │       └── DetalleViewModel.kt
            │
            └── res/
                │
                ├── drawable/
                │   ├── coche_deportivo.jpg
                │   ├── coche_super.jpg
                │   └── coche_utilitario.jpg
                │
                ├── layout/
                │   ├── activity_main.xml
                │   ├── activity_lista.xml
                │   ├── activity_detalle.xml
                │   ├── activity_login.xml
                │   ├── activity_registro.xml
                │   └── fila_coche.xml
                │
                ├── raw/
                │   ├── motor_deportivo.mp3
                │   ├── motor_super.mp3
                │   └── motor_utilitario.mp3
                │
                ├── values/
                │   ├── colors.xml
                │   ├── strings.xml
                │   └── themes.xml
                │
                └── xml/
                    ├── backup_rules.xml
                    ├── data_extraction_rules.xml
                    └── file_paths.xml
```

### Descripción de las principales clases

**Gestión de vehículos**
- `MainActivity.kt`: pantalla principal, formulario de vehículos, comprobación de sesión, saludo personalizado y cierre de sesión.
- `ListaActivity.kt`: muestra los vehículos almacenados.
- `DetalleActivity.kt`: presenta la información completa del vehículo.
- `CocheAdapter.kt`: adapta los datos para mostrarlos en el RecyclerView.
- `Vehiculo.kt`: entidad Room que representa un vehículo.
- `VehiculoDao.kt`: operaciones de consulta, inserción y eliminación.
- `AppDatabase.kt`: configuración de la base de datos local.
- `Coche.kt` y `Garaje.kt`: clases auxiliares del modelo de coches.

**Autenticación y usuarios**
- `LoginActivity.kt`: gestiona el inicio de sesión mediante Firebase Authentication.
- `RegistroActivity.kt`: permite registrar nuevos usuarios, validar los datos y guardar su perfil en Firestore.
- `AndroidManifest.xml`: declara las actividades de la aplicación.

**Fotografías y ubicación**
- `Fotos.kt`: funciones auxiliares para crear, copiar y cargar fotografías.
- `file_paths.xml`: configuración de las rutas utilizadas por FileProvider.

**Conexión a Internet y caché**
- `RetrofitClient.kt`: configuración del cliente Retrofit.
- `WikipediaApiService.kt`: definición de las peticiones a Wikipedia REST API.
- `WikiSummaryResponse.kt`: modelo de datos para interpretar la respuesta JSON.
- `MarcaInfo.kt`: entidad Room para almacenar la información de las marcas.
- `MarcaInfoDao.kt`: operaciones de acceso a la información almacenada.
- `WikipediaRepository.kt`: gestiona las consultas online y la recuperación de datos locales.
- `WikipediaResult.kt`: resultado de la consulta, incluyendo la información obtenida y el estado de conexión.
- `DetalleViewModel.kt`: gestiona los estados de carga, éxito y error que utiliza la pantalla de detalle.

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos

- Android Studio instalado.
- JDK compatible con la configuración de Gradle del proyecto.
- Emulador Android o dispositivo físico.
- Conexión a Internet.
- Proyecto de Firebase configurado con Authentication y Cloud Firestore.

### Instalación y ejecución

1. Clona el repositorio de GitHub o descarga el proyecto.
2. Abre Android Studio.
3. Selecciona **Open** y busca la carpeta raíz del proyecto, donde se encuentra `settings.gradle.kts`.
4. Comprueba que el archivo `google-services.json` está dentro de la carpeta `app`.
5. Espera a que Gradle sincronice el proyecto y descargue las dependencias necesarias.
6. Selecciona un emulador Android o conecta un dispositivo físico.
7. Pulsa **Run ▶** para compilar y ejecutar la aplicación.

### Pruebas de funcionamiento

**1. Registro de usuario**

1. Abre la aplicación sin una sesión iniciada.
2. Comprueba que aparece la pantalla de Login.
3. Accede al formulario de registro.
4. Introduce un nombre, correo electrónico y contraseña válidos.
5. Comprueba que se crea la cuenta y se accede a la pantalla principal.
6. Verifica en Firebase Authentication que aparece el nuevo usuario.
7. Comprueba en Cloud Firestore que se ha creado su documento dentro de `usuarios`, identificado mediante su UID.

**2. Inicio de sesión**

1. Cierra la sesión actual.
2. Introduce un correo electrónico y contraseña incorrectos.
3. Comprueba que aparece un mensaje de error y que la aplicación no se cierra.
4. Introduce unas credenciales correctas.
5. Comprueba que se accede a la pantalla principal.

**3. Sesión persistente**

1. Inicia sesión correctamente.
2. Cierra la aplicación completamente.
3. Vuelve a abrirla.
4. Comprueba que accede directamente a la pantalla principal sin solicitar nuevamente las credenciales.

**4. Cierre de sesión y seguridad**

1. Pulsa el botón de cerrar sesión.
2. Comprueba que vuelve a la pantalla de Login.
3. Pulsa el botón Atrás del dispositivo.
4. Comprueba que no se puede regresar a la pantalla principal sin iniciar sesión.

**5. Perfil de usuario y Firestore**

1. Inicia sesión con una cuenta registrada.
2. Comprueba que aparece el saludo personalizado con el nombre del usuario.
3. Verifica que el perfil contiene los campos `nombre`, `email` y `fechaRegistro`.
4. Comprueba que las contraseñas no se almacenan en Firestore.

**6. Funcionalidades anteriores**

1. Registra nuevos vehículos y comprueba que se almacenan en Room.
2. Accede al listado y comprueba que aparecen correctamente.
3. Prueba la eliminación de vehículos.
4. Comprueba la captura de fotografías y la selección desde la galería.
5. Verifica la obtención de coordenadas GPS.
6. Accede al detalle de un vehículo y comprueba la información de Wikipedia.
7. Comprueba la recuperación de información almacenada en Room sin conexión.
8. Verifica la reproducción de los sonidos de motor.

---

<div align="center">

**Proyecto académico · 2.º DAM**

*Programación Multimedia y Dispositivos Móviles*

</div>
