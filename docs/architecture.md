# Arquitectura de MediConecta

Aplicación Android nativa (`minSdk 26`, `targetSdk 35`, Kotlin 2.0) organizada bajo arquitectura **MVVM** con persistencia local en **Room / SQLite**, concurrencia mediante **Kotlin Coroutines**, estados reactivos con **`StateFlow`** y enlaces de vista con **ViewBinding**.

```mermaid
flowchart TD
    UI["Activities / Fragments (ViewBinding + repeatOnLifecycle)"] --> VM["ViewModels (StateFlow + viewModelScope)"]
    VM --> REPO["AppRepository (Mutex seed + Dispatchers.Default PBKDF2)"]
    REPO --> DB["AppDatabase (Room v2)"]
    DB --> DAOS["UserDao / DirectoryDao / AppointmentDao / HistoryDao / MedicationDao"]
    REPO --> HASH["PasswordHasher (PBKDF2WithHmacSHA256)"]
    UI --> SESS["SessionManager (SharedPreferences)"]
```

## Capas principales

- **Presentación (`ui/`):**
  - `ui/auth/`: `LoginActivity`, `RegisterActivity`, `ForgotPasswordActivity`.
  - `ui/main/`: `MainActivity` con barra inferior de 5 pestañas y navegación por gestos horizontales.
  - `ui/home/`: `HomeFragment` (resumen del paciente, accesos rápidos y próxima cita).
  - `ui/citas/`: `AppointmentsFragment`, `AppointmentAdapter` y `AppointmentFormActivity`.
  - `ui/historial/`: `HistoryFragment`, `HistoryAdapter` y `HistoryDetailActivity` (diagnósticos, tratamientos y exámenes).
  - `ui/medicamentos/`: `MedicationsFragment` y `MedicationAdapter` (disponibilidad hospitalaria + farmacias alternativas).
  - `ui/mapas/`: `LocationsFragment`, `LocationAdapter` y `LocationDetailActivity` (apertura de rutas con `geo:` en Google Maps y llamadas con `Intent.ACTION_DIAL`).
  - `ui/perfil/`: `ProfileActivity` (edición de datos del paciente y contacto de emergencia).
- **Estado y lógica de pantalla (`viewmodel/`):**
  - `AuthViewModel`, `HomeViewModel`, `AppointmentsViewModel`, `HistoryViewModel`, `MedicationsViewModel`, `LocationsViewModel`, `ProfileViewModel`.
- **Datos (`data/`):**
  - `AppDatabase` (11 entidades Room relacionales con llaves foráneas en cascada e índices únicos).
  - `DatabaseSeeder` (precarga idempotente en transacción para entorno académico de demostración).
  - `AppRepository` (acceso unificado a DAOs, verificación de credenciales y consultas combinadas de inventario).
- **Utilidades (`util/`):**
  - `PasswordHasher` (sal aleatoria `SecureRandom` + PBKDF2 HMAC-SHA256 a 12,000 iteraciones + comparación en tiempo constante).
  - `SessionManager` (`SharedPreferences` locales de sesión).
  - `DateUtils` (formato e inspección ISO `LocalDate`).
  - `ValidationUtils` (validación de correo, separación de nombre/apellido e iniciales).
