# Implementación Proyecto V3: Login y Firebase en GarajeApp 🚗🔥

Se ha integrado **Firebase Authentication** y **Cloud Firestore** en GarajeApp V3, cumpliendo con la rúbrica de la actividad y garantizando la preservación completa de todas las funcionalidades anteriores (Room, Cámara/Galería, GPS, RecyclerView, MediaPlayer y API Wikipedia).

---

## 📁 Archivos Creados y Modificados

### 1. Archivos Creados
- **`activity_login.xml`**: Layout para inicio de sesión con campos de email, contraseña, indicador de carga y botón de navegación hacia el registro.
- **`activity_registro.xml`**: Layout para registro con nombre completo, email, contraseña, confirmación de contraseña, indicador de carga y enlace a inicio de sesión.
- **`LoginActivity.kt`**:
  - Inicia sesión con `signInWithEmailAndPassword()`.
  - Muestra mensajes de error claros mediante `Toast`.
  - Navega a `MainActivity` limpiando la pila con `FLAG_ACTIVITY_NEW_TASK or FLAG_ACTIVITY_CLEAR_TASK`.
- **`RegistroActivity.kt`**:
  - Validaciones estrictas: campos obligatorios, formato de email (`Patterns.EMAIL_ADDRESS`), contraseña de al menos 6 caracteres y coincidencia de contraseñas.
  - Creación de cuenta con `createUserWithEmailAndPassword()`.
  - Guardado del perfil en Cloud Firestore en la colección `usuarios/{uid}` guardando `nombre`, `email` y `fechaRegistro` (**sin guardar la contraseña**).
  - Manejo cuidadoso de errores: si la cuenta de Auth se crea pero falla la escritura en Firestore, muestra un mensaje explícito y **no** informa de un registro exitoso.

### 2. Archivos Modificados
- **`activity_main.xml`**:
  - Incorporado en la parte superior el encabezado con el saludo al usuario (`tvSaludoUsuario`) y el botón para cerrar sesión (`btnCerrarSesion`), conservando **absolutamente todos** los controles, botones y vistas del formulario y multimedia anteriores.
- **`MainActivity.kt`**:
  - **Comprobación de sesión en `onCreate`**: Verifica `FirebaseAuth.getInstance().currentUser`. Redirige inmediatamente a `LoginActivity` si es nulo (evitando comprobaciones repetidas en `onResume`).
  - **Saludo personalizado**: Consulta una sola vez en `onCreate` el documento `usuarios/{uid}` en Firestore para obtener el nombre del usuario y mostrar `"¡Hola, $nombre!"`.
  - **Cierre de sesión**: Botón que ejecuta `signOut()`, muestra un `Toast` y redirige a `LoginActivity` con `FLAG_ACTIVITY_NEW_TASK or FLAG_ACTIVITY_CLEAR_TASK` para impedir volver mediante el botón *Atrás*.
  - Conserva íntegramente todos los métodos miembros, launchers de cámara/galería/GPS, Room, SharedPreferences y navegación previa.
- **`AndroidManifest.xml`**:
  - Registradas las actividades `LoginActivity` y `RegistroActivity`.
- **`app/build.gradle.kts`**:
  - Ajustado `firebase-bom` a la versión `33.9.0` para garantizar total compatibilidad con Kotlin.

---

## 🧪 Guía de Verificación Manual de Pruebas

1. **Control de Sesión al Abrir la App**:
   - Inicia la aplicación por primera vez (sin usuario autenticado).
   - Verifica que abre directamente la pantalla de inicio de sesión (`LoginActivity`).

2. **Registro de Usuario en Auth y Firestore**:
   - Pulsa en "¿No tienes cuenta? Regístrate aquí".
   - Prueba las validaciones: deja campos vacíos, usa un email con formato incorrecto o pon contraseñas que no coincidan. Comprueba que se muestran `Toast` descriptivos.
   - Introduce un nombre (ej. *Ángel*), un correo y una contraseña de 6+ caracteres.
   - Pulsa **Registrarse**:
     - Se crea el usuario en **Firebase Authentication**.
     - Se crea el documento en **Firestore** en `usuarios/{uid}` con los campos `nombre`, `email` y `fechaRegistro`.
     - Aparece el mensaje "Registro completado con éxito" y redirige a `MainActivity`.

3. **Saludo Personalizado y Cierre de Sesión**:
   - En `MainActivity`, comprueba que el encabezado muestra `"¡Hola, Ángel!"`.
   - Pulsa **Cerrar sesión**:
     - Se ejecuta `signOut()` y redirige a `LoginActivity`.
     - Presiona el botón **Atrás** del dispositivo $\rightarrow$ Verifica que no se permite volver a la pantalla principal protegida.

4. **Inicio de Sesión**:
   - Introduce credenciales incorrectas $\rightarrow$ Comprueba el mensaje de error.
   - Introduce el correo y contraseña registrados $\rightarrow$ Inicia sesión y accede a `MainActivity`.

5. **Verificación de Funcionalidades Anteriores (V2)**:
   - Añade un coche con foto (Cámara/Galería) y posición GPS.
   - Abre la lista del garaje (RecyclerView con Room).
   - Abre la ficha de detalle (reproducción de motor con MediaPlayer e historia/imagen de la marca cargada desde la API de Wikipedia con caché local).
