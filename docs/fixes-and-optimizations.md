# Correcciones y optimizaciones aplicadas

Base consolidada desde `MediConectaGithub` (incorporando `AppDatabase` v2, navegación por gestos en `MainActivity`, coordenadas ajustadas y `NestedScrollView` en pantallas de detalle/recuperación) con limpieza y mejoras sobre lógica, seguridad y concurrencia:

1. **Higiene de repositorio y privacidad (`DatabaseSeeder.kt`, `settings.gradle.kts`, `.gitignore`):**
   - Se excluyeron `.gradle/`, `.idea/`, `.kotlin/`, `build/` y `local.properties` (rutas locales de SDK) del control de versiones.
   - Se restauró `rootProject.name = "MediConecta"` en `settings.gradle.kts`.
   - Se reemplazaron las cédulas precargadas de ejemplo por identificadores sintéticos (`8-000-0001`..`8-000-0003`) para no exponer identificaciones personales en un repositorio público.
2. **Eliminación de consulta N+1 en inventario (`Daos.kt`, `Models.kt`, `AppRepository.kt`):**
   - Antes `AppRepository.getMedicationCards()` ejecutaba una consulta individual a `inventario_farmacia` por cada medicamento agotado en el hospital. Se reemplazó por `MedicationDao.getPharmaciesForMedications(medicationIds)` con cláusula `IN (...)` por lotes, agrupada en memoria por `medicamentoId`.
3. **Hashing fuera del hilo principal y comparación en tiempo constante (`PasswordHasher.kt`, `AppRepository.kt`):**
   - `PasswordHasher` ahora usa `java.util.Base64` (compatible con Android API 26+ y pruebas unitarias JVM sin dependencias del framework) y `MessageDigest.isEqual(...)` para evitar comparaciones vulnerables a timing.
   - `AppRepository` ejecuta `DatabaseSeeder.seedIfNeeded`, `PasswordHasher.hash` y `PasswordHasher.verify` bajo `Dispatchers.Default` en lugar de bloquear el hilo UI durante las iteraciones PBKDF2.
   - `AppRepository.register()` valida explícitamente duplicados tanto de correo como de cédula antes de insertar.
4. **Corrección de condiciones de carrera y bugs de UX en ViewModels y UI:**
   - `AppointmentsViewModel.cancel()`: ejecuta cancelación y recarga secuencialmente antes de emitir el estado con `"Cita cancelada"`, evitando que `load()` sobrescribiera el mensaje.
   - `MedicationsViewModel.refresh()`: cancela el `refreshJob` previo ante cambios rápidos de filtro/hospital y desactiva el indicador de carga si no hay hospital válido.
   - `HistoryViewModel.load()`: conserva el filtro activo (`Todos` / `2026` / `2025`) al recargar los datos.
   - `AppointmentFormActivity`: evita recargas competidoras de `loadDoctors()` disparadas por `OnItemSelectedListener` durante la inicialización del formulario y cancela búsquedas previas de médicos; corrige `String.format` con `Locale.US`.
   - `MainActivity.setupSwipeNavigation()`: corregida la dirección del gesto horizontal (`deltaX < 0` avanza a la siguiente pestaña y `deltaX > 0` retrocede a la anterior).
   - `ForgotPasswordActivity`, `AppointmentAdapter` y `MedicationAdapter`: prevención de doble envío, formato de hora consistente sin emoji residual y formato numérico decimal estable (`Locale.US`).
   - `themes.xml` y `MedicationsFragment`: añadido `tools:targetApi="27"` en `android:windowLightNavigationBar` (corrigiendo error `NewApi` de Android Lint para `minSdk 26`) y reemplazo del setter obsoleto `chipCornerRadius` por `shapeAppearanceModel`.
5. **Reutilización y pruebas unitarias (`ValidationUtils.kt`, `MediConectaUnitTest.kt`, CI):**
   - Consolidada la validación de correo, partición de nombres e iniciales en `ValidationUtils`.
   - Añadidas pruebas unitarias JVM para `PasswordHasher`, `DateUtils`, `ValidationUtils` y mapeo de modelos, junto con flujo CI que ejecuta `testDebugUnitTest`, `lintDebug` y `assembleDebug`.
