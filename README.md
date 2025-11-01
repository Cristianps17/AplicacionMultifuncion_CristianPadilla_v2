# Proyecto Android - App Multifunción

Este repositorio contiene el código fuente de una aplicación Android multifuncional.

## 1. Descripción General

La aplicación cuenta con una pantalla principal que sirve como un centro de control para acceder a diversas utilidades. El objetivo del proyecto es demostrar la comprensión y aplicación de conceptos clave del desarrollo en Android, incluyendo la gestión de Activities, el uso de Intents (explícitos e implícitos), la solicitud de permisos en tiempo de ejecución y el almacenamiento de preferencias de usuario.

## 2. Características Implementadas

La aplicación se compone de las siguientes funcionalidades:

### a. Pantalla Principal (`MainActivity`)

- **Interfaz de Usuario:** Presenta un saludo personalizado al usuario y cuatro botones con iconos para acceder a las diferentes funciones.
- **Personalización:** El nombre del usuario se puede configurar en la pantalla de "Configuración" y se muestra dinámicamente en el saludo.
- **Navegación:** Actúa como punto de entrada a todas las demás funcionalidades de la app.

### b. Llamada Telefónica (`CallActivity`)

- **Intent Implícito (`ACTION_DIAL`):** Abre la aplicación de teléfono del sistema con un número pre-cargado.
- **Permisos en Tiempo de Ejecución:** Solicita el permiso `CALL_PHONE` en dispositivos con Android 6.0 (API 23) o superior antes de intentar acceder a la funcionalidad de llamada.
- **Configuración de Número:** Permite al usuario introducir un número manualmente. Además, carga automáticamente un número por defecto si este ha sido guardado previamente en la pantalla de configuración.

### c. Navegador Web

- **Intent Implícito (`ACTION_VIEW`):** Lanza el navegador web por defecto del dispositivo para abrir una URL predefinida.

### d. Cronómetro (`StopwatchActivity`)

- **Intent Explícito:** Se accede a esta funcionalidad a través de un Intent explícito desde la pantalla principal.
- **Funcionalidad:** Implementa un cronómetro con controles para iniciar, detener y reiniciar la cuenta.

### e. Envío de Email

- **Intent Implícito (`ACTION_SENDTO`):** Abre el cliente de correo electrónico del usuario, listo para enviar un mensaje a una dirección predefinida.
- **Compatibilidad (Queries):** El `AndroidManifest.xml` ha sido configurado para declarar la intención de interactuar con aplicaciones de correo, asegurando la compatibilidad con las restricciones de visibilidad de paquetes de Android 11 (API 30) y superior.

### f. Pantalla de Configuración (`ConfigActivity`)

- **Preferencias Compartidas (`SharedPreferences`):** Permite al usuario guardar configuraciones que persisten entre sesiones de la aplicación.
- **Funcionalidades Configurables:**
    - **Nombre de Usuario:** El nombre introducido aquí se usa para personalizar el saludo en la pantalla principal.
    - **Número de Teléfono por Defecto:** El número guardado se carga automáticamente en la pantalla de llamada.

## 3. Decisiones de Diseño y Arquitectura

- **Interfaz Gráfica:** Se ha optado por un diseño limpio y centrado en el usuario, utilizando `LinearLayout` y `ImageButton` para una navegación clara e intuitiva.
- **Gestión de Permisos:** La lógica de solicitud de permisos se ha implementado siguiendo las mejores prácticas recomendadas por Google, verificando la versión del SDK antes de solicitar permisos.
- **Navegación entre Activities:** Se utiliza una combinación de Intents explícitos (para navegar dentro de la propia app) e implícitos (para interactuar con otras apps del sistema), demostrando el dominio de ambos conceptos.
- **Persistencia de Datos:** `SharedPreferences` se utiliza como una solución ligera y eficiente para guardar datos de configuración simples, como el nombre de usuario y el número de teléfono.

## 4. Estructura del Proyecto

El proyecto sigue la estructura estándar de una aplicación Android:

- `app/src/main/java`: Contiene el código fuente en Kotlin para todas las Activities.
- `app/src/main/res/layout`: Archivos XML que definen la interfaz de usuario de cada Activity.
- `app/src/main/res/drawable`: Recursos gráficos, como los iconos vectoriales utilizados en los botones.
- `app/src/main/AndroidManifest.xml`: Manifiesto de la aplicación, donde se declaran los componentes, permisos y queries.
- `app/build.gradle.kts`: Script de configuración de Gradle para la compilación del proyecto y la gestión de dependencias.