<div align="center">

# 時 tokiro.

**Tu tiempo. Tu ritmo.**

Agenda personal multiplataforma · Kotlin · Compose Multiplatform

**Estado:** Transición Sprint 1 → Sprint 2 · Cierre técnico por confirmar

</div>

## Sobre Tokiro

Tokiro es un proyecto de aplicación multiplataforma para Android, Windows y web que nace con el objetivo de facilitar la organización del tiempo mediante una agenda visual de 24 horas. Permitirá planificar clases, trabajo, estudio, entrenamientos, citas y otras actividades desde una única interfaz, con datos locales e independientes en cada dispositivo. El funcionamiento sin conexión en web queda sujeto a validación.

Además de construir una aplicación útil, el proyecto tiene una finalidad formativa: aprender a desarrollar software mantenible de forma autónoma, aplicando buenas prácticas, arquitectura limpia y una metodología profesional de trabajo.

## Funcionalidades previstas del MVP

- Agenda diaria de 24 horas con bloques proporcionales a la duración de cada actividad.
- Selector semanal, calendario mensual y navegación inferior entre Agenda, Calendario, Categorías y Ajustes.
- Creación, consulta, edición y eliminación de actividades; consulta rápida mediante un panel inferior (*Bottom Sheet*).
- Validación de horarios para impedir solapamientos, permitiendo actividades consecutivas.
- Actividades que atraviesan la medianoche, representadas en los días correspondientes sin duplicar registros.
- Categorías personalizables por nombre y color; reasignación a «Otros» al eliminar una categoría.
- Persistencia local de actividades, categorías y preferencias.
- Temas Carbon Light y Carbon Black, con opción de seguir la apariencia del sistema.

El MVP no incluirá cuentas, backend, sincronización entre dispositivos, iOS nativo ni actividades recurrentes. Estas últimas se contemplan para versiones posteriores.

## Tecnologías previstas

| Área | Tecnología |
|---|---|
| Lenguaje | Kotlin |
| Entorno | IntelliJ IDEA |
| Interfaz | Compose Multiplatform y Material 3 |
| Multiplataforma | Kotlin Multiplatform (Android, JVM Desktop, Kotlin/JS y Kotlin/Wasm) |
| Navegación | Navigation Compose |
| Arquitectura y estado | Clean Architecture simplificada, MVVM y UDF |
| Asincronía | Coroutines, Flow y StateFlow |
| Fechas y horas | `kotlinx-datetime` |
| Persistencia | Almacenamiento local por plataforma; Room/SQLite y DataStore como candidatos pendientes de validación web |
| Compilación | Gradle Kotlin DSL |
| Pruebas | kotlin.test y pruebas de integración/UI |
| Control de versiones | Git, SourceTree y GitHub |
| Integración continua | GitHub Actions (prevista) |

## Arquitectura

El proyecto tiene cuatro módulos Gradle y tres capas previstas en el código compartido. Se introducirán nuevas abstracciones o módulos únicamente cuando aporten un beneficio real.

```text
androidApp/      # Entrada Android
desktopApp/      # Entrada Windows (JVM)
webApp/          # Entrada web (JS y Wasm)
shared/
└── src/commonMain/kotlin/  # Código compartido; paquetes previstos
    ├── presentation/      # Pantallas, componentes, ViewModels y estado
    ├── domain/            # Modelos, reglas y contratos de repositorios
    └── data/              # Implementaciones, persistencia y mapeadores
```

La capa de dominio será independiente de Android, Compose y del almacenamiento concreto. Las capas de presentación y datos dependerán de sus contratos. Los repositorios comenzarán en memoria y posteriormente se sustituirán por implementaciones persistentes.

## Identidad visual

Tokiro combina una estética japonesa minimalista con rojo, negro y tonos neutros. Su identidad incluye el kanji 時, la marca `tokiro.` y la tipografía Manrope.

| Elemento | Carbon Light | Carbon Black |
|---|---|---|
| Encabezado | `#121212` | `#0C0C0C` |
| Fondo principal | `#F5F5F5` | `#0C0C0C` |
| Superficie | `#FFFFFF` | `#181818` |
| Rojo de marca | `#C62828` | `#C62828` |
| Acento | `#C62828` | `#EF5350` |

El Sprint 1 incorpora el símbolo vectorial, Manrope, temas y navegación Floating Icon (icono activo blanco sobre cuadrado rojo elevado). Verificar el resultado final por plataforma; las capturas definitivas quedan pendientes.

## Roadmap

| Sprint | Objetivo | Versión objetivo | Estado |
|---|---|---|---|
| 0 | Project Planning | — | Completado |
| 1 | Project Foundation | `v0.1.0` | Implementación guiada; cierre por confirmar |
| 2 | Daily Schedule UI | `v0.2.0` | Pendiente |
| 3 | Domain & State Management | `v0.3.0` | Pendiente |
| 4 | Event Management | `v0.4.0` | Pendiente |
| 5 | Category Management | `v0.5.0` | Pendiente |
| 6 | Local Persistence | `v0.6.0` | Pendiente |
| 7 | MVP Completion | `v1.0.0` | Pendiente |

## Metodología de desarrollo

Utilizamos Git desde la terminal de SourceTree, una rama por bloque funcional o sprint, Conventional Commits y un merge al finalizar el bloque. GitHub Projects queda descartado. El código y los commits se escriben en inglés; interfaz y explicaciones en español. Textos, dimensiones, colores y tipografía centralizados desde el inicio.

El desarrollo será incremental: analizar, diseñar, implementar, probar, revisar y documentar. Se priorizará la comprensión del código y la justificación de las decisiones frente a la velocidad de implementación.

## Instalación y ejecución

El proyecto inicial ya existe. Abrir la raíz en IntelliJ IDEA, sincronizar Gradle y utilizar las configuraciones de ejecución `androidApp`, `desktopApp` y `webApp`. En Windows se recomienda una unidad NTFS (la instalación de dependencias web falló en exFAT).

| Destino | Estado de la prueba inicial |
|---|---|
| Android | Ejecutado en emulador |
| Windows | Compilación confirmada |
| Web en PC | Ejecución confirmada |
| iPhone (Safari) | Pendiente; acceso por red local no resuelto |

Estados según las pruebas comunicadas durante el desarrollo; volver a comprobar tras reorganizar la raíz. No hay APK de distribución ni versión publicada. La aplicación web instalable y el almacenamiento sin conexión en Safari aún no están implementados ni verificados.

## Documentación

La revisión v1.2 de los documentos Markdown sustituye las decisiones técnicas del PDF histórico v1.0.

- [Definición del proyecto (ES)](docs/project-definition.es.md): requisitos, arquitectura, reglas de negocio, diseño, backlog y roadmap.
- [Project Definition (EN)](docs/project-definition.md): versión inglesa del documento maestro.

- [Guía de desarrollo](docs/development-guidelines.md).
- [Estado actual y transición](docs/project-status.md).
- [Product Backlog](docs/product-backlog.md).

## Autor

José Martínez — Proyecto personal de aprendizaje y portfolio.

## Licencia

Pendiente de definir; el repositorio es público según la configuración elegida. Este documento no concede una licencia de software.
