# MediConecta

Aplicación Android nativa desarrollada en **Kotlin**, **XML (ViewBinding)** y **Room (SQLite)** bajo arquitectura **MVVM** con **Coroutines** y **`StateFlow`**. Permite a un paciente gestionar su cuenta y perfil médico, agendar y reprogramar citas, revisar su historial clínico y exámenes, consultar disponibilidad de medicamentos por hospital o farmacias alternativas y abrir ubicaciones en Google Maps o marcador telefónico.

Proyecto académico grupal desarrollado para **Herramientas de Programación Aplicada IV (HPA IV)** en la Universidad Tecnológica de Panamá (UTP).

## Equipo y módulos

- **Andrés Soto:** configuración del proyecto, esquema Room (`AppDatabase`), autenticación y sesión (`LoginActivity`, `RegisterActivity`, `PasswordHasher`), perfil del paciente, `HomeFragment`, barra de navegación e integración final.
- **Roger Herman:** hospitales, farmacias, especialidades, doctores, gestión/formulario de citas y detalle de ubicaciones con `Intent` hacia Google Maps y teléfono.
- **Alan Aguilar:** historial médico, detalle de exámenes, catálogo de medicamentos, inventario hospitalario/farmacias y filtros de búsqueda.

## Funcionalidades

- **Autenticación y sesión local:** inicio de sesión, registro de pacientes y recuperación simulada con contraseñas cifradas mediante **PBKDF2-HMAC-SHA256** (`12,000` iteraciones + salt aleatorio) y persistencia de sesión en `SharedPreferences`.
- **Citas médicas:** alta, consulta, reprogramación y cancelación lógica en SQLite seleccionando hospital, especialidad y médico disponible.
- **Historial y exámenes:** listado cronológico filtrable por año (`Todos`, `2026`, `2025`) y vista de detalle con diagnóstico, tratamiento, observaciones y resultados de laboratorio.
- **Medicamentos y farmacias alternativas:** consulta de inventario por hospital con búsqueda en tiempo real (`debounce` de 250 ms); cuando un medicamento está agotado en el hospital seleccionado, lista farmacias con existencias y precio referencial ordenadas por costo.
- **Ubicaciones:** directorio de hospitales y farmacias de Panamá con apertura directa de coordenadas en Google Maps (`geo:`) o marcador telefónico (`tel:`).

## Requisitos y ejecución

- **Android Studio** (Ladybug / 2024+ recomendado), **JDK 17** y **Android SDK 35** (`minSdk 26` / Android 8.0+).
- **Para abrir y compilar:**
  1. Clona este repositorio y abre la carpeta raíz `mediconecta` en Android Studio.
  2. Permite que Gradle (`8.9`) sincronice dependencias e inicie la descarga de paquetes.
  3. Ejecuta en un emulador o dispositivo Android 8.0+ (también puedes verificar por consola):

```bash
./gradlew testDebugUnitTest lintDebug assembleDebug
```

## Cuentas de prueba precargadas

| Usuario | Correo | Contraseña |
|---|---|---|
| Andrés Soto | `andres.demo@mediconecta.app` | `Andres123*` |
| Roger Herman | `roger.demo@mediconecta.app` | `Roger123*` |
| Alan Aguilar | `alan.demo@mediconecta.app` | `Alan123*` |

## Estructura del proyecto

```text
mediconecta/
├── app/
│   ├── build.gradle.kts        # Configuración Android (compileSdk 35, Kotlin 2.0, Room 2.6.1)
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/utp/mediconecta/
│       │   │   ├── data/       # Entidades Room (11 tablas), DAOs, DatabaseSeeder y AppRepository
│       │   │   ├── viewmodel/  # ViewModels con StateFlow por módulo
│       │   │   ├── ui/         # Activities, Fragments y Adapters (auth, home, citas, historial, medicamentos, mapas, perfil)
│       │   │   └── util/       # PasswordHasher, SessionManager, DateUtils y ValidationUtils
│       │   └── res/            # Layouts XML, drawables vectoriales, colores y estilos Material
│       └── test/               # Pruebas unitarias JVM (JUnit 4)
├── docs/                       # Arquitectura, optimizaciones aplicadas y reparto del equipo
├── gradle/wrapper/             # Gradle 8.9 wrapper
└── .github/workflows/tests.yml # CI en Android: pruebas unitarias, lint y build Debug
```

## Documentación adicional

- [Arquitectura de MediConecta](docs/architecture.md)
- [Correcciones y optimizaciones aplicadas](docs/fixes-and-optimizations.md)
- [Equipo, división de módulos y notas académicas](docs/team-and-notes.md)
