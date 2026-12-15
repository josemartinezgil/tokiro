# Tokiro — Documento de definición del proyecto

**Sprint 0 · Revisión v1.1 durante el Sprint 1 · 15/12/2026**

Marca: 時 tokiro. — *Tu tiempo. Tu ritmo.*

## 1. Visión y alcance del producto

Tokiro es una agenda personal multiplataforma para Android, Windows y web destinada a planificar las 24 horas del día: clases, trabajo, estudio, entrenamiento, citas y otras actividades. También es un proyecto de aprendizaje centrado en la mantenibilidad, el desarrollo autónomo y los flujos de trabajo profesionales.

**MVP:** agenda diaria, selector semanal, calendario mensual, navegación inferior de cuatro secciones, CRUD de actividades y panel inferior de detalles, prohibición de solapamientos, actividades que atraviesan la medianoche, categorías personalizables, almacenamiento local, preferencias de apariencia, pruebas y documentación.

**Fuera del alcance:** recurrencia, duplicación, vista semanal de varias columnas, arrastrar y redimensionar, recordatorios, estadísticas, widgets, iconos personalizados y selector RGB, importación/exportación, Google Calendar, cuentas, nube/backend, sincronización entre dispositivos e iOS nativo.

**Requisitos no funcionales:** persistencia exclusivamente local y funcionamiento sin conexión como objetivo (en web requiere validar almacenamiento y caché); interfaz en español; formato de 24 horas y semana que comienza el lunes; interfaz accesible y comprensible; código y nomenclatura en inglés; separación clara de responsabilidades, dependencias justificadas y componentes reutilizables; pruebas progresivas, control de versiones y documentación. El desplazamiento fluido y las operaciones de datos no bloqueantes son objetivos de diseño, no resultados medidos.

## 2. Tecnología y arquitectura

Kotlin Multiplatform, IntelliJ IDEA, Gradle Kotlin DSL, Compose Multiplatform, Material 3, Navigation Compose (versión multiplataforma compatible), ViewModel, Coroutines, Flow/StateFlow, kotlinx-datetime y kotlin.test. Room Multiplatform/SQLite y Preferences DataStore son candidatos de persistencia, no decisiones definitivas para web. Validar compatibilidad de cada dependencia con los tres destinos antes de adoptarla. Inyección manual de dependencias inicialmente; GitHub Actions de manera progresiva. No introducir Hilt ni módulos Gradle adicionales hasta que estén justificados.

Se utilizará Clean Architecture simplificada, MVVM y flujo unidireccional de datos (UDF). El código común se organizará dentro de `shared/src/commonMain/kotlin` en los paquetes `presentation`, `domain` y `data`. Presentación gestiona la interfaz, los ViewModels, el estado y las acciones. Dominio contiene los modelos, las reglas y los contratos de repositorios; se añadirán casos de uso solo cuando estén justificados. Datos implementa los repositorios, inicialmente en memoria y después mediante adaptadores de almacenamiento local, entidades, DAO y mapeadores cuando proceda. Presentación y datos dependen del dominio, no al revés; dominio no debe depender de Android, Compose ni de una implementación concreta de persistencia. El punto de composición proporciona las implementaciones.

Nombre de proyecto: `Tokiro`; repositorio: `josemartinezgil/tokiro`; paquete previsto: `com.josemartinez.tokiro` (comprobar el identificador real en Gradle). Raíz local: `C:\Projects\TOKIRO`.

### Módulos generados

| Módulo | Responsabilidad |
|---|---|
| `shared` | Interfaz, dominio y estado compartidos; contratos y adaptadores de datos. |
| `androidApp` | Entrada de Android. |
| `desktopApp` | Entrada de escritorio JVM para Windows. |
| `webApp` | Entrada web para navegador mediante Kotlin/Wasm. |

Cada instalación o contexto de almacenamiento mantiene su propia agenda. No existe backend ni sincronización. El iPhone accederá mediante Safari y, si las pruebas lo permiten, una aplicación web añadida a la pantalla de inicio. No se incluye destino iOS nativo. Validar Safari, instalación web, caché sin conexión y persistencia antes de cerrar el MVP; comprobar viabilidad de almacenamiento antes del Sprint 6. No se presupone que una biblioteca compatible con Android y escritorio lo sea también con web.

## 3. Dominio y reglas de negocio

| Entidad | Atributos |
|---|---|
| Event | `id: Long`, `title: String`, `description: String?`, `startDateTime: LocalDateTime`, `endDateTime: LocalDateTime`, `categoryId: Long` |
| Category | `id: Long`, `name: String`, `color: String` (representación propuesta) |

Una categoría puede tener cero o más actividades; toda actividad referencia una categoría existente. «Otros» tiene una identidad estable e independiente de su nombre visible.

| ID | Regla |
|---|---|
| RB01–04 | Exigir un título no vacío tras eliminar los espacios exteriores, y fechas y horas de inicio y finalización válidas. |
| RB05–06 | La finalización debe ser estrictamente posterior al inicio; no se admiten actividades de duración cero. |
| RB07–09 | Exigir una categoría existente; descripción opcional; permitir fechas pasadas y futuras. |
| RB10 | Confirmar la eliminación de actividades. |
| RB11–13 | Nombre de categoría obligatorio y único, ignorando mayúsculas y espacios exteriores; color válido. |
| RB14–15 | Permitir editar categorías; las actividades asociadas reflejan sus cambios. |
| RB16–17 | Eliminar una categoría no debe eliminar sus actividades; «Otros» no puede eliminarse. |
| RB18 | Rechazar intervalos solapados; excluir la propia actividad al editarla. |
| RB19 | Admitir actividades que atraviesen la medianoche como un único registro con segmentos visuales por día. |
| RB20 | Confirmar la eliminación de una categoría y reasignar sus actividades a «Otros» de forma atómica. |

Utilizar intervalos semiabiertos `[start, end)`: hay solapamiento si y solo si `startA < endB && startB < endA`. Se permiten actividades consecutivas. Consultar las actividades que intersectan el día seleccionado (`start < dayEnd && end > dayStart`) y recortar sus segmentos visuales a los límites del día. Una actividad que finaliza a medianoche no genera un segmento vacío al día siguiente. Mantener una única identidad para editarla o eliminarla.

La eliminación y reasignación de categorías debe ser atómica, utilizando posteriormente una transacción o mecanismo atómico equivalente del almacenamiento elegido; preservar la integridad de claves foráneas sin eliminar actividades en cascada.

### Categorías iniciales

| Nombre en interfaz | Color |
|---|---|
| Clases | `#8B7DBB` |
| Trabajo | `#64748B` |
| Estudio | `#6586AE` |
| Gimnasio | `#688B78` |
| Personal | `#C48099` |
| Ocio | `#C39B62` |
| Otros | `#9E9E9E` |

Utilizar inicialmente una paleta predefinida. La política exacta para cambiar el nombre de «Otros» está pendiente; su identidad protegida debe mantenerse estable. La duración máxima, las actividades que abarcan varias noches, la granularidad de los selectores y el tratamiento de zonas horarias y cambios de hora requieren decisiones antes de la implementación.

## 4. Sistema de diseño

Concepto de logotipo A (Minimal) aprobado: kanji rojo 時 en vertical, marca `tokiro.` y punto rojo; la barra superior compacta utiliza kanji rojo, nombre blanco y punto rojo sobre negro. Eslogan: Tu tiempo. Tu ritmo. Manrope es la tipografía de la aplicación; minimalismo japonés contemporáneo, Red Balance + Red Signature. Los activos definitivos de logotipo e icono están pendientes.

| Token | Carbon Light | Carbon Black |
|---|---|---|
| Encabezado | `#121212` | `#0C0C0C` |
| Fecha | `#242424` | `#151515` |
| Fondo | `#F5F5F5` | `#0C0C0C` |
| Superficie | `#FFFFFF` | `#181818` |
| Texto principal | `#121212` | `#FFFFFF` |
| Texto secundario | `#616161` | `#A3A3A3` |
| Divisores | `#DADADA` | `#292929` |
| Marca | `#C62828` | `#C62828` |
| Acento | `#C62828` | `#EF5350` |

Colores adicionales de referencia: `#8E1B1B`, `#FFEBEE`, `#757575`, `#F7F7F7`. El encabezado de fecha utiliza gris claro para el mes, blanco para el día de la semana y `#EF5350` para el número del día y el icono del calendario en ambos temas. La apariencia del sistema es la opción predeterminada. Tipografía: peso 800 para el logotipo, 700 para títulos, 600 para subtítulos y acciones, 500 para horas y 400 para el cuerpo; tamaños provisionales de 32/28/22/18/14/12 sp. Verificar contraste, áreas táctiles, escalado del texto y representación de actividades cortas.

## 5. Experiencia de usuario y navegación

Cuatro destinos principales: Agenda, Calendario, Categorías y Ajustes. La navegación inferior es negra, con icono y texto rojos para la sección activa, grises para las inactivas y etiquetas visibles; ocultarla durante la creación y edición de actividades. Abrir la aplicación en la agenda de hoy.

- Agenda: marca, encabezado de fecha, selector semanal, agenda desplazable de 24 horas, bloques proporcionales, botón de añadir y creación desde franjas vacías. El acceso a Hoy y el indicador de hora actual son P1.
- Calendario: vista mensual, navegación entre meses, selección de fecha y regreso a la agenda.
- Formulario de actividad: título, fechas y horas de inicio y fin, categoría y descripción opcional; reutilizar el formulario para crear y editar. Pulsar una actividad abre el panel inferior de detalles; permite editar o confirmar su eliminación.
- Categorías: listado, creación y edición de nombre/color, confirmación de eliminación y reasignación.
- Ajustes: Carbon Light, Carbon Black o sistema; información de la aplicación. Persistir la preferencia localmente mediante el mecanismo compatible elegido.

Posibles componentes reutilizables: `TokiroTopBar`, `DateHeader`, `WeekSelector`, `DailyTimeline`, `HourLabel`, `EventBlock`, `CurrentTimeIndicator`, `AddEventButton`. Los nombres son provisionales.

## 6. Historias de usuario y criterios de aceptación

| ID | Historia | Criterios de aceptación |
|---|---|---|
| US01 | Agenda diaria | Mostrar el día completo, desplazamiento vertical, posiciones y alturas proporcionales a los intervalos. |
| US02 | Navegar entre fechas | Seleccionar fechas desde semana o mes; mostrar las actividades que intersectan el día; regresar a hoy (acceso P1). |
| US03 | Crear actividades | Exigir título, inicio, fin y categoría; descripción opcional; rechazar intervalos inválidos y solapamientos; mostrar tras guardar. |
| US04 | Actividades nocturnas | Fecha final seleccionable; una actividad visible en ambos días; editar o eliminar afecta a todos sus segmentos. |
| US05 | Consultar y modificar actividades | Mostrar detalles en un Bottom Sheet; reutilizar formulario de edición; confirmar eliminación; aplicar validaciones. |
| US06 | Personalizar categorías | Inicializar categorías, crear y editar, nombres únicos, colores y actualización de las actividades asociadas. |
| US07 | Eliminar categorías | Confirmar, reasignar a «Otros» y protegerla de la eliminación; conservar todas las actividades. |
| US08 | Elegir apariencia | Carbon Light, Carbon Black y sistema; conservar la preferencia. |
| US09 | Conservar la planificación | Datos disponibles sin conexión y recuperados al cerrar y volver a abrir. |

## 7. Git y GitHub

Configuración inicial propuesta: GitHub Flow (`main` y ramas temporales), repositorio público de portfolio, merge commits, Conventional Commits, GitHub Projects, Issues/PR/documentación en inglés. Estas opciones no se seleccionaron individualmente y siguen siendo ajustables. El usuario confirma que ha creado el repositorio remoto público y el local mediante SourceTree; primer commit, conexión, push y GitHub Projects pendientes. SourceTree será la herramienta principal para operaciones Git. Esta traducción y el README en español se preparan a petición del usuario, manteniendo la versión inglesa del documento.

Ramas: `feature/`, `fix/`, `refactor/`, `docs/`, `test/`, `chore/`, `hotfix/`; inglés en minúsculas y kebab-case. Commits: `type(scope): description` con verbos en imperativo en inglés. Tipos: feat, fix, refactor, docs, test, style (formato), chore, build, ci, perf. Ejemplo: `fix(events): prevent overlapping events`.

Flujo: Issue y criterios → actualizar main → crear rama → analizar e implementar → commits pequeños → pruebas → PR con cambios e Issue asociada → autorrevisión → merge → cerrar Issue y eliminar rama.

Tablero: Backlog, Ready, In Progress, In Review, Done. Etiquetas: feature, bug, enhancement, documentation, design, testing, refactor, architecture. Milestones por sprint. Versionado inspirado en SemVer; tags y releases. CI más adelante: compilación, pruebas unitarias, lint; proteger main cuando esté disponible, sin exigir un revisor distinto en un proyecto individual. Nunca subir secretos.

**Definition of Done:** cumplir criterios de aceptación, compilación correcta, sin errores conocidos introducidos, arquitectura y nomenclatura respetadas, código legible y sin duplicación innecesaria, pruebas pertinentes ejecutadas, documentación actualizada si procede, PR revisada e integrada. Aplicar los criterios pertinentes a las tareas exclusivamente documentales.

Documentación propuesta: `README.md`, `CHANGELOG.md`, `docs/project-definition.md`, `docs/project-definition.es.md`, opcionalmente `docs/architecture.md`, `docs/design-system.md`, `docs/business-rules.md`, `.github/pull_request_template.md`, `.github/ISSUE_TEMPLATE/` y `.github/workflows/`. Crear progresivamente.

## 8. Roadmap

| Sprint | Versión | Entregable |
|---|---|---|
| 1 — Project Foundation | v0.1.0 | Proyecto ejecutable, temas, recursos, estructura de paquetes y cuatro destinos navegables. |
| 2 — Daily Agenda UI | v0.2.0 | Agenda de 24 horas, calendario y bloques con datos de ejemplo. |
| 3 — Domain & State Management | v0.3.0 | Modelos, reglas, repositorios en memoria, ViewModel, estado reactivo y pruebas. |
| 4 — Event Management | v0.4.0 | CRUD de actividades, Bottom Sheet, validaciones y actividades nocturnas. |
| 5 — Category Management | v0.5.0 | CRUD de categorías, colores y reasignación segura. |
| 6 — Local Persistence | v0.6.0 | Persistencia local compatible por plataforma, preferencias, atomicidad y pruebas de integración. |
| 7 — MVP Completion | v1.0.0 | Pruebas, accesibilidad, documentación y release. |

**Validación aplazada de TK-001:** Safari en iPhone no cargó durante la prueba por red local; la causa no está confirmada. Retomar antes del Sprint 6 y mantener abierta hasta verificar acceso, instalación y persistencia. El PDF v1.0 se conserva como histórico de la planificación original para Android; esta revisión prevalece.

No se han comprometido fechas de entrega. Aprender cada concepto cuando resulte necesario: fundamentos y Git/Compose (S1), layouts y fechas (S2), MVVM/UDF/repositorios/testing (S3), formularios e intervalos (S4), CRUD e integridad (S5), persistencia local/preferencias/transacciones (S6), QA/CI/release (S7).

Método de aprendizaje: analizar, introducir la teoría necesaria, diseñar responsabilidades, implementar incrementalmente, explicar, probar, revisar y documentar. Priorizar la comprensión frente a la velocidad y evitar la sobreingeniería.

## 9. Product Backlog

Épicas: EP01 Fundamentos del proyecto; EP02 Sistema de diseño; EP03 Agenda diaria; EP04 Calendario y navegación; EP05 Gestión de actividades; EP06 Gestión de categorías; EP07 Persistencia local; EP08 Ajustes y preferencias; EP09 Aseguramiento de calidad; EP10 Documentación y lanzamiento.

P0 = imprescindible; P1 = importante, aplazable con decisión explícita; P2 = deseable en el futuro. 62 tareas: 57 P0 y 5 P1. Los identificadores son internos, no números reales de Issues de GitHub. Agrupar tareas relacionadas en PR cuando proceda.

| ID | Sprint | Área | Tarea | Prioridad |
|---|---:|---|---|---|
| TK-001 | 1 | Fundamentos | Inicializar el proyecto multiplataforma | P0 |
| TK-002 | 1 | Fundamentos | Configurar Git y GitHub | P0 |
| TK-003 | 1 | Fundamentos | Definir la estructura de paquetes | P0 |
| TK-004 | 1 | Fundamentos | Configurar las dependencias del proyecto | P0 |
| TK-005 | 1 | Diseño | Configurar el tema Carbon Light | P0 |
| TK-006 | 1 | Diseño | Configurar el tema Carbon Black | P0 |
| TK-007 | 1 | Diseño | Integrar la tipografía Manrope | P0 |
| TK-008 | 1 | Diseño | Integrar el logotipo e icono de Tokiro | P0 |
| TK-009 | 1 | Navegación | Implementar la barra de navegación inferior | P0 |
| TK-010 | 2 | Agenda | Implementar la distribución de la pantalla de agenda | P0 |
| TK-011 | 2 | Agenda | Implementar la agenda de 24 horas | P0 |
| TK-012 | 2 | Agenda | Implementar bloques de actividades reutilizables | P0 |
| TK-013 | 2 | Agenda | Posicionar actividades según inicio y duración | P0 |
| TK-014 | 2 | Agenda | Implementar el indicador de hora actual | P1 |
| TK-015 | 2 | Calendario | Implementar el selector semanal de fechas | P0 |
| TK-016 | 2 | Calendario | Implementar el calendario mensual | P0 |
| TK-017 | 2 | Calendario | Implementar el acceso directo a Hoy | P1 |
| TK-018 | 3 | Dominio | Definir el modelo de dominio Event | P0 |
| TK-019 | 3 | Dominio | Definir el modelo de dominio Category | P0 |
| TK-020 | 3 | Dominio | Definir los contratos de repositorios | P0 |
| TK-021 | 3 | Dominio | Implementar las reglas de validación de actividades | P0 |
| TK-022 | 3 | Dominio | Implementar la detección de solapamientos | P0 |
| TK-023 | 3 | Dominio | Implementar la lógica de fechas que atraviesan medianoche | P0 |
| TK-024 | 3 | Dominio | Implementar AgendaViewModel | P0 |
| TK-025 | 3 | Dominio | Implementar el estado reactivo de la interfaz | P0 |
| TK-026 | 3 | Pruebas | Probar las reglas de negocio de actividades | P0 |
| TK-027 | 3 | Dominio | Implementar los repositorios en memoria | P0 |
| TK-028 | 4 | Actividades | Implementar el formulario de creación de actividades | P0 |
| TK-029 | 4 | Actividades | Crear actividades desde franjas horarias vacías | P0 |
| TK-030 | 4 | Actividades | Implementar selectores de fecha y hora | P0 |
| TK-031 | 4 | Actividades | Implementar la creación de actividades | P0 |
| TK-032 | 4 | Actividades | Implementar el panel inferior de detalles de actividad | P0 |
| TK-033 | 4 | Actividades | Implementar la edición de actividades | P0 |
| TK-034 | 4 | Actividades | Implementar la eliminación de actividades | P0 |
| TK-035 | 4 | Actividades | Impedir actividades solapadas | P0 |
| TK-036 | 4 | Actividades | Admitir actividades que atraviesan medianoche | P0 |
| TK-037 | 4 | Actividades | Mostrar los segmentos diarios de actividades nocturnas | P0 |
| TK-038 | 4 | Pruebas | Probar la gestión de actividades | P0 |
| TK-039 | 5 | Categorías | Implementar las categorías iniciales | P0 |
| TK-040 | 5 | Categorías | Implementar la pantalla de gestión de categorías | P0 |
| TK-041 | 5 | Categorías | Implementar la creación de categorías | P0 |
| TK-042 | 5 | Categorías | Implementar el selector de color de categorías | P0 |
| TK-043 | 5 | Categorías | Implementar la edición de categorías | P0 |
| TK-044 | 5 | Categorías | Implementar la eliminación y reasignación de categorías | P0 |
| TK-045 | 5 | Categorías | Proteger la categoría de respaldo Otros | P0 |
| TK-046 | 5 | Pruebas | Probar las reglas de negocio de categorías | P0 |
| TK-047 | 6 | Persistencia | Validar y configurar el almacenamiento local por plataforma | P0 |
| TK-048 | 6 | Persistencia | Implementar estructuras y adaptadores de almacenamiento (DAO cuando proceda) | P0 |
| TK-049 | 6 | Persistencia | Implementar el mapeo entre dominio y base de datos | P0 |
| TK-050 | 6 | Persistencia | Implementar repositorios persistentes | P0 |
| TK-051 | 6 | Persistencia | Implementar la transacción de reasignación de categorías | P0 |
| TK-052 | 6 | Ajustes | Implementar la pantalla de ajustes | P0 |
| TK-053 | 6 | Ajustes | Persistir las preferencias de apariencia localmente | P0 |
| TK-054 | 6 | Pruebas | Probar la integración de base de datos y repositorios | P0 |
| TK-055 | 7 | Calidad | Revisar accesibilidad y contraste en las plataformas | P0 |
| TK-056 | 7 | Calidad | Revisar los estados de interfaz y el tratamiento de errores | P0 |
| TK-057 | 7 | Pruebas | Implementar las pruebas críticas de interfaz | P0 |
| TK-058 | 7 | Calidad | Realizar la revisión final de arquitectura | P1 |
| TK-059 | 7 | Calidad | Configurar CI con GitHub Actions | P1 |
| TK-060 | 7 | Documentación | Completar el README y la documentación técnica | P0 |
| TK-061 | 7 | Documentación | Preparar capturas de la aplicación | P1 |
| TK-062 | 7 | Lanzamiento | Preparar la versión v1.0.0 | P0 |

## 10. Casos críticos de prueba

| Caso | Resultado esperado |
|---|---|
| 16:00–18:00 y 17:00–19:00 | Rechazar solapamiento. |
| 16:00–17:00 y 17:00–18:00 | Permitir ambas actividades. |
| Viernes 22:00 a sábado 06:00 | Un registro y segmentos en ambos días. |
| Actividad nocturna termina a las 06:00; nueva actividad a las 05:00 | Rechazar solapamiento. |
| Finaliza a las 00:00 | No generar segmento vacío al día siguiente. |
| Editar sin cambiar intervalo | No detectar conflicto consigo misma. |
| Título vacío o fin anterior o igual al inicio | Rechazar. |
| « Gimnasio » frente a «gimnasio» | Rechazar duplicado. |
| Eliminar categoría con actividades / eliminar Otros | Reasignar a Otros / impedir eliminación. |
| Cerrar y volver a abrir o cambiar el tema | Recuperar datos y preferencia. |

## 11. Posibles funcionalidades posteriores al MVP

Recurrencia (máxima prioridad futura), duplicación, recordatorios, vista semanal, estadísticas, widgets, iconos personalizados, arrastrar y redimensionar, exportación/importación, Google Calendar, sincronización en la nube e iOS nativo. Las prioridades son provisionales.

## 12. Decisiones pendientes y siguiente paso

Confirmar la configuración de Git, la política de licencia pública, el identificador real del paquete, los activos definitivos del logotipo e icono, las versiones del SDK y dependencias, el contraste de accesibilidad, los límites temporales y la política de zonas horarias. Son decisiones de implementación, no afirmaciones de trabajo realizado. El proyecto inicial ya se ha generado. Según las comprobaciones del usuario, Android y web funcionan en el PC y Desktop compila; Safari en iPhone sigue sin validarse. Tras mover el proyecto a NTFS y unificar su raíz, queda verificar nuevamente la ejecución. No se han implementado funcionalidades de negocio ni ejecutado sus tests.

Siguiente paso: continuar Sprint 1 — TK-002, revisar archivos pendientes en SourceTree y realizar el primer commit. Mantener la validación de iPhone abierta, sin bloquear el desarrollo compartido.
