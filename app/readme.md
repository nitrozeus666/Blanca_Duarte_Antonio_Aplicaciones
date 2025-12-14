# Documentación del Proyecto: Tarea 2 PMDP

Esta aplicación ha sido desarrollada utilizando **Kotlin** y **Jetpack Compose**. A continuación se detalla la implementación de cada una de las partes.

## 📱 1. Menú Principal

Lo primero que he realizado para construir el menú ha sido definir los **colores** que voy a utilizar para mantener una estética consistente.

<img src="screenshots/image.png" width="250" alt="Captura de los colores"

He creado una función composable llamada `MenuPrincipal`, la cual estructura la pantalla utilizando un **Scaffold**. Este componente nos permite dividir la interfaz en dos partes fundamentales:

*   **TopBar**: Una barra situada en la parte superior (`TopAppBar`) que contiene el título de la aplicación y un icono representativo.
*   **Content**: El cuerpo de la pantalla. Aquí he utilizado una `Column` que contiene **tres botones**, uno correspondiente a cada ejercicio de la tarea.

---

<img src="screenshots/image-2.png" width="250" alt="Captura del menú"

## 🌐 2. Ejercicio 1: Intents y WebViews

Para resolver este ejercicio, he estructurado la solución en dos partes:

### Interfaz de Usuario (`Ejercicio1Screen`)
He creado una pantalla que contiene una `Column`. En su interior se encuentran:
*   Un **OutlinedTextField** para que el usuario introduzca la dirección web.
*   Dos **Botones** que ejecutan las acciones de navegación.

### Lógica de Navegación
He definido dos funciones específicas para manejar los *Intents*:
1.  **`abrirNavegadorExterno`**: Esta función utiliza un *Intent implícito* para abrir la dirección URL introducida directamente en el navegador predeterminado del emulador o dispositivo.
2.  **`abrirActividadWebView`**: Esta función utiliza un *Intent explícito* para abrir nuestra propia pantalla (`WebViewActivity`), donde se carga la web dentro de la aplicación.

---

<img src="screenshots/image-3.png" width="250" alt="Captura del ejercicio1"

## 🧮 3. Ejercicio 2: Cálculo de Cuadrados Perfectos

Para este ejercicio he creado la pantalla `Ejercicio2Screen`.

### Gestión de Estado e Interfaz
*   He implementado un **bloque de estado** para guardar en tiempo real lo que escribe el usuario.
*   La interfaz consta de una `Column` con dos pares de Texto + `TextField` donde se introducen los dos números del rango.
*   Un botón **"Calcular"** que acciona la lógica matemática.

### Lógica Matemática (`esCuadradoPerfecto`)
Esta función determina si un número es un cuadrado perfecto:
*   Si el número es menor a 0, devuelve `false`.
*   Si es positivo, calculamos su raíz cuadrada utilizando `sqrt`.

### 🛡️ Control de Errores
He implementado un bloque **`try-catch`** para garantizar que la aplicación no se cierre si ocurre un error:
*   Capturamos la excepción `NumberFormatException` (por ejemplo, si el usuario introduce letras en lugar de números).
*   En caso de error, se muestra un mensaje informativo al usuario: *"Error: Por favor, introduzca solo números enteros válidos."*

<img src="screenshots/image-4.png" width="250" alt="Captura del ejercicio2"