# Tarea Evaluable Tema 2 - App Multiherramientas

Este repositorio contiene el código fuente de una aplicación Android multifuncional desarrollada en Kotlin como parte de la segunda tarea evaluable de la asignatura.

## Funcionalidades Implementadas

La aplicación se compone de varias pantallas y herramientas diseñadas para cumplir con los requisitos de la práctica.

### 1. Pantalla de Configuración

Se ha desarrollado una pantalla de configuración robusta que permite al usuario personalizar su experiencia. Incluye:

*   **Validación de campos**: Se comprueba que los datos introducidos por el usuario sean correctos antes de continuar.
*   **DatePicker**: Un selector de fechas para que el usuario pueda introducir su fecha de nacimiento o cualquier otra fecha relevante.
*   **RadioButtons y CheckBox**: Para la selección de opciones excluyentes y múltiples.
*   **Spinner**: Un menú desplegable para seleccionar un tiempo de espera predefinido, que se utiliza en otras partes de la app.

### 2. Lógica de Carga

Para simular una pantalla de carga inicial y cumplir con los requisitos de la práctica, se ha implementado una pantalla de bienvenida que utiliza `Thread.sleep()` en el hilo principal. Un `ProgressBar` informa visualmente al usuario del progreso de esta carga simulada.

### 3. Menú Principal

El menú principal de la aplicación presenta un diseño personalizado y atractivo:

*   **GridLayout**: Se utiliza un `GridLayout` para organizar las diferentes opciones de la app en una cuadrícula, optimizando el espacio y mejorando la experiencia de usuario.
*   **Iconos Vectoriales**: Cada opción del menú está representada por un icono vectorial (`Vector Drawable`) para garantizar una alta calidad visual en cualquier densidad de pantalla.

### 4. Minijuegos

Se han incluido dos minijuegos sencillos y entretenidos:

*   **Juego de Cartas**: Basado en una lógica similar a un juego de dados, esta actividad genera un resultado aleatorio al pulsar un botón. En lugar de imágenes, se utilizan cambios de color y diferentes iconos del sistema para representar gráficamente la "carta" que ha salido.
*   **Narrador de Chistes**: Esta divertida funcionalidad utiliza el motor `TextToSpeech` (TTS) del sistema operativo para leer en voz alta chistes seleccionados al azar de una lista predefinida en español.

## Notas

La aplicación ha sido compilada, desplegada y probada en un dispositivo físico para asegurar su correcto funcionamiento fuera del emulador.