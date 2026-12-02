<div align="center">

# 📊 ezEncuestaFx

<p align="center">
  <b>Aplicación de escritorio moderna y robusta desarrollada en JavaFX para la creación, gestión, validación en tiempo real y exportación de encuestas personalizadas.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" alt="Java 21">
  <img src="https://img.shields.io/badge/JavaFX-21.0.6-blue?style=for-the-badge&logo=java" alt="JavaFX">
  <img src="https://img.shields.io/badge/PostgreSQL-Database-336791?style=for-the-badge&logo=postgresql" alt="PostgreSQL">
  <img src="https://img.shields.io/badge/Apache%20POI-Word%20Export-2B579A?style=for-the-badge&logo=microsoftword" alt="Apache POI">
  <img src="https://img.shields.io/badge/JasperReports-Analytics-red?style=for-the-badge" alt="JasperReports">
  <img src="https://img.shields.io/badge/Google%20Gemini-AI%20Integration-4285F4?style=for-the-badge&logo=google" alt="Google Gemini">
  <img src="https://img.shields.io/badge/Maven-Build%20System-C71A36?style=for-the-badge&logo=apachemaven" alt="Maven">
</p>

---

</div>

## 📑 Tabla de Contenidos

- [✨ Características Principales](#-características-principales)
- [🛠️ Tecnologías y Librerías](#️-tecnologías-y-librerías)
- [📁 Arquitectura y Estructura del Proyecto](#-arquitectura-y-estructura-del-proyecto)
- [🗄️ Configuración de la Base de Datos](#️-configuración-de-la-base-de-datos)
- [🤖 Integración con Inteligencia Artificial (Google Gemini)](#-integración-con-inteligencia-artificial-google-gemini)
- [🚀 Guía de Instalación y Ejecución](#-guía-de-instalación-y-ejecución)
- [⌨️ Menús y Atajos de Teclado](#️-menús-y-atajos-de-teclado)
- [📊 Reportes con JasperReports](#-reportes-con-jasperreports)
- [🔒 Seguridad y Cifrado de Contraseñas](#-security)

---

## ✨ Características Principales

### 🏗️ Constructor Dinámico de Encuestas
- **Título personalizado** y gestión completa de preguntas de forma intuitiva.
- **Tipos de respuesta avanzados**:
  - 📝 **Texto (Abierta):** Campo de entrada libre para respuestas alfanuméricas.
  - 🔢 **Numérica:** Filtro en tiempo real que bloquea letras y caracteres especiales, permitiendo solo enteros y decimales.
  - 🔘 **Selección Única:** Grupo exclusivo (`RadioButton`) para elegir una única opción.
  - ☑️ **Selección Múltiple:** Casillas independientes (`CheckBox`) para marcar múltiples opciones simultáneamente.
- **Reglas de Obligatoriedad:** Configuración individual de preguntas obligatorias (`*`) u opcionales.

### 🤖 Generación de Preguntas con IA (Google Gemini)
- Integración nativa con la API de **Google Gemini (`gemini-3.5-flash-lite`)**.
- Capacidad para generar automáticamente preguntas estructuradas y variadas a partir de un tema ingresado por el usuario.

### 💾 Banco de Preguntas Inteligente
- Cada pregunta creada se almacena automáticamente en el banco personal del usuario.
- Permite buscar, filtrar por tipo, consultar en qué encuestas previas se utilizaron y reutilizarlas en nuevas encuestas con un solo clic.

### 👁️ Vista Previa Interactiva y Simulador de Validación
- Panel derecho con renderizado instantáneo de la encuesta.
- Simulador interactivo para verificar que las reglas de validación y obligatoriedad funcionen correctamente antes de exportar.

### 📄 Exportación Profesional
- **Exportación a Microsoft Word (`.docx`)** mediante **Apache POI**: Genera documentos limpios con metadatos, fecha, indicadores de obligatoriedad y campos formateados.
- **Reportes analíticos con JasperReports**: Generación de informes profesionales (`.jrxml`) visualizables, imprimibles o exportables a PDF.

---

## 🛠️ Tecnologías y Librerías

| Tecnología | Versión | Propósito en el Proyecto |
| :--- | :--- | :--- |
| **Java (JDK)** | 21 | Lenguaje de programación principal (Sistema de Módulos JPMS) |
| **JavaFX** | 21.0.6 | Framework de interfaz gráfica (`Controls`, `FXML` y CSS personalizado) |
| **Scene Builder** | 21+ | Diseño visual de interfaces FXML (`encuesta-view.fxml`, etc.) |
| **PostgreSQL & JDBC** | 42.7.4 | Motor de base de datos relacional para usuarios, encuestas y preguntas |
| **Apache POI** | 5.3.0 | Generación automatizada de documentos `.docx` |
| **JasperReports** | 6.21.3 | Creación de reportes y visualización en tiempo real (`JasperViewer`) |
| **Google Gson** | 2.11.0 | Análisis y serialización de JSON (consumo de API Gemini) |
| **Apache Maven** | 3.9+ | Gestión de dependencias y ciclo de vida de compilación |
| **JUnit Jupiter** | 5.12.1 | Pruebas unitarias |

---

## 📁 Arquitectura y Estructura del Proyecto

```text
ezEncuestaFX/
├── pom.xml                                  # Configuración de Maven y dependencias
├── database/
│   └── ezencuesta.sql                       # Script SQL de creación de tablas y relaciones
└── src/
    └── main/
        ├── java/
        │   ├── module-info.java             # Declaración de módulos JPMS
        │   └── com/tuempresa/ezencuestafx/
        │       ├── Launcher.java            # Punto de entrada (main wrapper para JavaFX)
        │       ├── HelloApplication.java    # Inicializador de la aplicación y vista de Login
        │       ├── controller/
        │       │   ├── LoginController.java         # Lógica de inicio de sesión
        │       │   ├── SignupController.java        # Registro de nuevos usuarios
        │       │   ├── EncuestaController.java      # Constructor, menús, validación y exportación Word
        │       │   └── BancoPreguntasController.java# Gestión y reutilización del banco de preguntas
        │       ├── db/
        │       │   ├── Conexion.java                # Gestión de conexiones JDBC a PostgreSQL
        │       │   ├── UsuarioDAO.java              # Operaciones de base de datos para usuarios
        │       │   ├── PreguntaDAO.java             # Operaciones CRUD para el banco de preguntas
        │       │   ├── EncuestaDAO.java             # Guardado y carga de encuestas y relaciones
        │       │   └── Seguridad.java               # Hashing seguro de contraseñas (PBKDF2)
        │       ├── model/
        │       │   ├── Usuario.java                 # Entidad de usuario
        │       │   ├── Encuesta.java                # Entidad de encuesta
        │       │   ├── Pregunta.java                # Entidad de pregunta y reglas
        │       │   ├── OpcionesPregunta.java        # Opciones de selección
        │       │   └── TipoPregunta.java            # Enum (TEXTO, NUMERICA, SELECCION_UNICA, etc.)
        │       ├── service/
        │       │   └── GeminiPreguntaService.java   # Cliente HTTP para generación de preguntas con IA
        │       └── util/
        │           ├── Sesion.java                  # Control de sesión activa del usuario
        │           ├── Navegacion.java              # Utilidad de cambio de escenas FXML
        │           ├── Animaciones.java             # Transiciones, efectos visuales y sacudidas de error
        │           ├── Iconos.java                  # Iconografía y recursos visuales
        │           ├── Reportes.java                # Generador de reportes JasperReports
        │           └── VerContrasena.java           # Utilidad para alternar visibilidad de contraseñas
        └── resources/
            └── com/tuempresa/ezencuestafx/
                ├── login-view.fxml                  # Vista de inicio de sesión
                ├── signup-view.fxml                 # Vista de registro
                ├── encuesta-view.fxml               # Vista principal del constructor de encuestas
                ├── banco-preguntas-view.fxml        # Vista del banco de preguntas
                ├── estilos.css                      # Hoja de estilos global moderna
                ├── db.properties                    # Parámetros de conexión a PostgreSQL
                └── reportes/
                    ├── encuesta.jrxml               # Plantilla JasperReports para encuestas individuales
                    └── resumen_encuestas.jrxml      # Plantilla JasperReports para resumen general
```

---

## 🗄️ Configuración de la Base de Datos

1. **Crear la base de datos** en PostgreSQL (mediante `psql` o pgAdmin):
   ```sql
   CREATE DATABASE ezencuesta;
   ```

2. **Ejecutar el script SQL**:
   Importa o ejecuta el contenido del archivo [`database/ezencuesta.sql`](database/ezencuesta.sql) en la base de datos `ezencuesta`.

3. **Configurar las credenciales**:
   Edita el archivo `src/main/resources/com/tuempresa/ezencuestafx/db.properties` con tus credenciales de PostgreSQL:
   ```properties
   db.url=jdbc:postgresql://localhost:5432/ezencuesta
   db.usuario=postgres
   db.contrasena=tu_contraseña_segura
   ```

---

## 🤖 Integración con Inteligencia Artificial (Google Gemini)

La aplicación permite generar preguntas automáticas usando Google Gemini. Para habilitar esta función:
1. Obtén una API Key gratuita en [Google AI Studio](https://aistudio.google.com/).
2. Configura la variable de entorno en tu sistema operativo:
   - **En Windows (PowerShell):**
     ```powershell
     $env:GEMINI_API_KEY="tu_clave_de_api"
     ```
   - **En Linux / macOS:**
     ```bash
     export GEMINI_API_KEY="tu_clave_de_api"
     ```

---

## 🚀 Guía de Instalación y Ejecución

### Prerrequisitos
- **JDK 21** instalado y configurado en el `PATH`.
- **Apache Maven 3.9+**.
- **PostgreSQL** corriendo localmente o en un servidor accesible.

### Pasos para clonar y ejecutar:

1. **Clonar el repositorio** (o descomprimir el proyecto):
   ```bash
   git clone https://github.com/tu-usuario/ezEncuestaFx.git
   cd ezEncuestaFx
   ```

2. **Compilar el proyecto con Maven**:
   ```bash
   mvn clean compile
   ```

3. **Ejecutar la aplicación JavaFX**:
   ```bash
   mvn javafx:run
   ```

---

## ⌨️ Menús y Atajos de Teclado

La interfaz cuenta con una barra de menús superior completa con las siguientes opciones:

- **Archivo (`Alt + A`)**:
  - Nueva Encuesta (`Ctrl + N`)
  - Abrir Encuesta (`Ctrl + O`)
  - Guardar Encuesta (`Ctrl + S`)
  - Exportar a Word `.docx` (`Ctrl + E`)
  - Salir (`Ctrl + Q`)
- **Preguntas (`Alt + P`)**:
  - Abrir Banco de Preguntas (`Ctrl + B`)
  - Validar Encuesta (`F5`)
  - Limpiar Formulario
- **Cuenta (`Alt + C`)**:
  - Cerrar Sesión (`Ctrl + L`)
- **Ayuda (`Alt + Y`)**:
  - Acerca de ezEncuestaFx

---

## 🔒 Seguridad

- **Cifrado de Contraseñas:** Las credenciales de usuario nunca se almacenan en texto plano. Se utiliza el algoritmo estándar de la industria **PBKDF2WithHmacSHA256** con sal (`salt`) aleatoria por cada usuario mediante la clase [`Seguridad.java`](src/main/java/com/tuempresa/ezencuestafx/db/Seguridad.java).

---

<div align="center">
  <p>Desarrollado con ❤️ usando JavaFX y PostgreSQL.</p>
</div>
