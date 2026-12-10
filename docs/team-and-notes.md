# Equipo, división de módulos y notas académicas

Proyecto final de **Herramientas de Programación Aplicada IV (HPA IV)** — Universidad Tecnológica de Panamá (UTP).

## Distribución del desarrollo

| Integrante | Módulos y aportes |
|---|---|
| **Andrés Soto** | Configuración general del proyecto, Room y `AppDatabase`, autenticación (inicio de sesión, registro y sesión), perfil del paciente, `HomeFragment`, navegación inferior e integración final. |
| **Roger Herman** | Catálogo de hospitales, farmacias, especialidades y doctores, gestión y formulario de citas, pantalla de ubicaciones e integración con Google Maps / teléfono. |
| **Alan Aguilar** | Historial médico, detalle de diagnósticos y exámenes, catálogo de medicamentos, inventarios de hospitales y farmacias, búsqueda y filtros. |

## Cuentas de demostración (entorno local)

Precargadas automáticamente al iniciar por `DatabaseSeeder` con datos académicos ficticios:

| Usuario | Correo | Contraseña |
|---|---|---|
| Andrés Soto | `andres.demo@mediconecta.app` | `Andres123*` |
| Roger Herman | `roger.demo@mediconecta.app` | `Roger123*` |
| Alan Aguilar | `alan.demo@mediconecta.app` | `Alan123*` |

> [!NOTE]
> Todos los datos médicos, citas, diagnósticos, inventarios y recuperaciones de contraseña en esta aplicación son **simulados localmente en SQLite (Room)** con fines académicos.
