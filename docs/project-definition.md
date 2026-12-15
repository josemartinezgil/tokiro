# Tokiro — Project Definition Document

**Sprint 0 · Revision v1.1 during Sprint 1 · 2026-12-15**

Brand: 時 tokiro. — *Tu tiempo. Tu ritmo.*

## 1. Product vision and scope

Tokiro is a multiplatform personal agenda for Android, Windows and web for planning a full 24-hour day: classes, work, study, training, appointments and other activities. It is also a learning project focused on maintainability, autonomous development and professional workflows.

**MVP:** daily timeline, week selector, monthly calendar, four-tab bottom navigation, event CRUD and bottom sheet, no overlapping events, cross-midnight events, customizable categories, local storage, appearance preferences, tests and documentation.

**Out of scope:** recurrence, duplication, weekly multi-column view, drag/resize, reminders, statistics, widgets, custom icons/RGB picker, import/export, Google Calendar, accounts, cloud/backend, cross-device synchronization and native iOS.

**Non-functional requirements:** local-only persistence and offline operation as a goal (web storage and caching must be validated); Spanish UI; 24-hour clock and Monday-first week; accessible, understandable UI; English code and naming; clear separation of concerns, justified dependencies and reusable components; progressive testing, source control and documentation. Smooth scrolling and non-blocking data operations are design goals, not measured claims.

## 2. Technology and architecture

Kotlin Multiplatform, IntelliJ IDEA, Gradle Kotlin DSL, Compose Multiplatform, Material 3, Navigation Compose (compatible multiplatform version), ViewModel, Coroutines, Flow/StateFlow, kotlinx-datetime and kotlin.test. Room Multiplatform/SQLite and Preferences DataStore are storage candidates, not final web decisions. Validate dependency compatibility across all three targets before adoption. Manual dependency injection first; GitHub Actions progressively. No Hilt or extra Gradle modules until justified.

Use simplified Clean Architecture, MVVM and unidirectional data flow. Organize common code in `shared/src/commonMain/kotlin` with packages `presentation`, `domain`, `data`. Presentation handles UI, ViewModels, state and actions. Domain contains models, rules and repository contracts; use cases only where justified. Data implements repositories, initially in-memory, then local storage adapters, entities, DAOs and mappers where applicable. Presentation and data depend on domain, not the reverse; domain must not depend on Android, Compose or a concrete storage implementation. The composition root supplies implementations.

Project name `Tokiro`, repository `josemartinezgil/tokiro`, proposed package `com.josemartinez.tokiro` (verify the actual identifier in Gradle). Local root: `C:\Projects\TOKIRO`.

### Generated modules

| Module | Responsibility |
|---|---|
| `shared` | Shared UI, domain and state; data contracts and adapters. |
| `androidApp` | Android entry point. |
| `desktopApp` | JVM desktop entry point for Windows. |
| `webApp` | Browser entry point via Kotlin/Wasm. |

Each installation or storage context has its own independent agenda. No backend or synchronization. iPhone access is planned through Safari and, if validated, a home-screen web app. Native iOS is excluded. Validate Safari, web installation, offline caching and persistence before MVP completion; validate storage feasibility before Sprint 6. Do not assume that Android/desktop dependencies also support web.

## 3. Domain and business rules

| Entity | Fields |
|---|---|
| Event | `id: Long`, `title: String`, `description: String?`, `startDateTime: LocalDateTime`, `endDateTime: LocalDateTime`, `categoryId: Long` |
| Category | `id: Long`, `name: String`, `color: String` (proposed representation) |

One category may have zero or more events; every event references an existing category. `Otros` has a stable identity independent of its display name.

| ID | Rule |
|---|---|
| RB01–04 | Require a non-blank trimmed title, valid start and end dates/times. |
| RB05–06 | End must be strictly after start; zero-duration events are invalid. |
| RB07–09 | Require an existing category; description optional; past and future dates allowed. |
| RB10 | Confirm event deletion. |
| RB11–13 | Category name required and unique ignoring case and outer whitespace; valid color. |
| RB14–15 | Allow category editing; linked events reflect the category changes. |
| RB16–17 | Deleting a category must not delete its events; Otros cannot be deleted. |
| RB18 | Reject overlapping intervals; exclude the edited event itself. |
| RB19 | Support cross-midnight events as one record, with per-day display segments. |
| RB20 | Confirm category deletion and atomically reassign its events to Otros. |

Use half-open intervals `[start, end)`: overlap iff `startA < endB && startB < endA`. Adjacent events are valid. Fetch events intersecting the selected day (`start < dayEnd && end > dayStart`) and clip display segments to that day. An event ending at midnight does not create an empty segment on the next day. Preserve one identity for editing/deletion.

Category deletion and reassignment must be atomic, using a transaction or equivalent atomic mechanism in the chosen storage; preserve foreign-key integrity without cascading event deletion.

### Initial categories

| UI name | Color |
|---|---|
| Clases | `#8B7DBB` |
| Trabajo | `#64748B` |
| Estudio | `#6586AE` |
| Gimnasio | `#688B78` |
| Personal | `#C48099` |
| Ocio | `#C39B62` |
| Otros | `#9E9E9E` |

Use a predefined color palette initially. The exact policy for renaming Otros is pending; its protected identity must remain stable. Maximum event duration, multi-night behavior, picker granularity, time-zone and daylight-saving semantics require decisions before implementation.

## 4. Design system

Approved logo concept A (Minimal): vertical red kanji 時, wordmark `tokiro.`, red dot; compact top bar uses red kanji, white wordmark and red dot on black. Tagline: Tu tiempo. Tu ritmo. Manrope is the application typeface; Japanese contemporary minimalism, Red Balance + Red Signature. Final production logo/icon assets are pending.

| Token | Carbon Light | Carbon Black |
|---|---|---|
| Header | `#121212` | `#0C0C0C` |
| Date | `#242424` | `#151515` |
| Background | `#F5F5F5` | `#0C0C0C` |
| Surface | `#FFFFFF` | `#181818` |
| Primary text | `#121212` | `#FFFFFF` |
| Secondary text | `#616161` | `#A3A3A3` |
| Dividers | `#DADADA` | `#292929` |
| Brand | `#C62828` | `#C62828` |
| Accent | `#C62828` | `#EF5350` |

Additional brand reference colors: `#8E1B1B`, `#FFEBEE`, `#757575`, `#F7F7F7`. Date header uses light gray month, white weekday and `#EF5350` day number/calendar accent in both themes. System theme is the default. Typography: 800 for logo, 700 titles, 600 subheadings/actions, 500 hour labels, 400 body; provisional sizes 32/28/22/18/14/12 sp. Verify contrast, touch targets, text scaling and short-event rendering.

## 5. UX and navigation

Four top-level destinations: Agenda, Calendario, Categorías, Ajustes. Bottom navigation is black with red selected icon/text, gray unselected, labels visible; hide it during event creation/editing. Launch on today’s agenda.

- Agenda: branding, date header, week selector, scrollable 24-hour timeline, proportional event blocks, add button and empty-slot creation. Today shortcut and current-time indicator are P1.

- Calendar: monthly view, month navigation, select date and return to agenda.

- Event form: title, start/end dates and times, category, optional description; same form for create/edit. Tap event to open detail bottom sheet; edit or confirm delete.

- Categories: list, create/edit name/color, confirm deletion and reassign.

- Settings: Carbon Light, Carbon Black or system; about page. Persist preference locally using the chosen compatible mechanism.

Potential reusable components: `TokiroTopBar`, `DateHeader`, `WeekSelector`, `DailyTimeline`, `HourLabel`, `EventBlock`, `CurrentTimeIndicator`, `AddEventButton`. Names are provisional.

## 6. User stories and acceptance criteria

| ID | Story | Acceptance criteria |
|---|---|---|
| US01 | Daily agenda | Show the full day, vertical scroll, event positions and heights proportional to their intervals. |
| US02 | Date navigation | Select dates from week or month; show events intersecting the day; return to today (P1 shortcut). |
| US03 | Create events | Require title, start, end and category; optional description; reject invalid intervals and overlaps; show after saving. |
| US04 | Cross-midnight events | Selectable end date; one event visible on both days; edit/delete affects all segments. |
| US05 | View and modify events | Show details in a bottom sheet; reuse edit form; confirm deletion; enforce validation. |
| US06 | Customize categories | Seed categories, create/edit, unique names, colors, and update associated events. |
| US07 | Delete categories | Confirm, reassign to Otros and protect Otros from deletion; preserve all events. |
| US08 | Choose appearance | Carbon Light, Carbon Black and system; persist preference. |
| US09 | Keep schedule | Data available offline and restored after closing and reopening. |

## 7. Git and GitHub

Initial proposed baseline: GitHub Flow (`main` + temporary branches), public portfolio repository, merge commits, Conventional Commits, GitHub Projects, English issues/PRs/documentation. These settings were not individually selected and remain adjustable. The user confirms creation of the public remote repository and local repository through SourceTree; initial commit, remote connection, push and GitHub Projects are pending. SourceTree is the primary Git client.

Branches: `feature/`, `fix/`, `refactor/`, `docs/`, `test/`, `chore/`, `hotfix/`; lowercase English kebab-case. Commits: `type(scope): description` using imperative English. Types: feat, fix, refactor, docs, test, style (formatting), chore, build, ci, perf. Example: `fix(events): prevent overlapping events`.

Workflow: issue and criteria → update main → create branch → analyze and implement → small commits → tests → PR with changes and linked issue → self-review → merge → close issue and delete branch.

Board: Backlog, Ready, In Progress, In Review, Done. Labels: feature, bug, enhancement, documentation, design, testing, refactor, architecture. Milestones by sprint. Versioning inspired by SemVer; tags and releases. CI later: build, unit tests, lint; protect main when supported, do not require a separate reviewer for solo work. Never commit secrets.

**Definition of Done:** acceptance criteria met, build passes, no known introduced errors, architecture and naming respected, readable and non-duplicated code, relevant tests run, documentation updated if applicable, PR reviewed and merged. Apply relevant criteria to documentation-only tasks.

Proposed repository docs: `README.md`, `CHANGELOG.md`, `docs/project-definition.md`, optional `docs/architecture.md`, `docs/design-system.md`, `docs/business-rules.md`, `.github/pull_request_template.md`, `.github/ISSUE_TEMPLATE/`, `.github/workflows/`. Create progressively.

## 8. Roadmap

| Sprint | Version | Deliverable |
|---|---|---|
| 1 — Project Foundation | v0.1.0 | Runnable project, themes, resources, package structure and four navigable destinations. |
| 2 — Daily Agenda UI | v0.2.0 | 24-hour timeline, calendar and sample event blocks. |
| 3 — Domain & State Management | v0.3.0 | Models, rules, in-memory repositories, ViewModel, reactive state and tests. |
| 4 — Event Management | v0.4.0 | Event CRUD, bottom sheet, validation and cross-midnight events. |
| 5 — Category Management | v0.5.0 | Category CRUD, colors and safe reassignment. |
| 6 — Local Persistence | v0.6.0 | Platform-compatible local storage, preferences, atomic operations and integration tests. |
| 7 — MVP Completion | v1.0.0 | Testing, accessibility, documentation and release. |

**Deferred TK-001 validation:** Safari on iPhone did not load during the local network test; the cause is unconfirmed. Revisit before Sprint 6 and keep open until access, installation and persistence are verified. The v1.0 PDF remains a historical record of the original Android plan; this revision takes precedence.

No calendar deadlines are committed. Learn each concept as it becomes necessary: foundation and Git/Compose (S1), layouts/dates (S2), MVVM/UDF/repositories/testing (S3), forms and intervals (S4), CRUD and integrity (S5), local storage/preferences/transactions (S6), QA/CI/release (S7).

Mentoring method: analyze, introduce necessary theory, design responsibilities, implement incrementally, explain, test, review and document. Prefer understanding over speed and avoid overengineering.

## 9. Product backlog

Epics: EP01 Project Foundation; EP02 Design System; EP03 Daily Agenda; EP04 Calendar & Navigation; EP05 Event Management; EP06 Category Management; EP07 Local Persistence; EP08 Settings & Preferences; EP09 Quality Assurance; EP10 Documentation & Release.

P0 = mandatory; P1 = important but deferrable with explicit decision; P2 = future desirable. 62 tasks: 57 P0 and 5 P1. IDs are internal, not actual GitHub issue numbers. Group related tasks into PRs when appropriate.

| ID | Sprint | Area | Task | Priority |
|---|---:|---|---|---|
| TK-001 | 1 | Foundation | Initialize multiplatform project | P0 |
| TK-002 | 1 | Foundation | Configure Git and GitHub | P0 |
| TK-003 | 1 | Foundation | Define package structure | P0 |
| TK-004 | 1 | Foundation | Configure project dependencies | P0 |
| TK-005 | 1 | Design | Configure Carbon Light theme | P0 |
| TK-006 | 1 | Design | Configure Carbon Black theme | P0 |
| TK-007 | 1 | Design | Integrate Manrope typography | P0 |
| TK-008 | 1 | Design | Integrate Tokiro logo and app icon | P0 |
| TK-009 | 1 | Navigation | Implement bottom navigation bar | P0 |
| TK-010 | 2 | Agenda | Implement agenda screen layout | P0 |
| TK-011 | 2 | Agenda | Implement 24-hour timeline | P0 |
| TK-012 | 2 | Agenda | Implement reusable event blocks | P0 |
| TK-013 | 2 | Agenda | Position events by start time and duration | P0 |
| TK-014 | 2 | Agenda | Implement current time indicator | P1 |
| TK-015 | 2 | Calendar | Implement weekly date selector | P0 |
| TK-016 | 2 | Calendar | Implement monthly calendar | P0 |
| TK-017 | 2 | Calendar | Implement today shortcut | P1 |
| TK-018 | 3 | Domain | Define Event domain model | P0 |
| TK-019 | 3 | Domain | Define Category domain model | P0 |
| TK-020 | 3 | Domain | Define repository contracts | P0 |
| TK-021 | 3 | Domain | Implement event validation rules | P0 |
| TK-022 | 3 | Domain | Implement overlap detection | P0 |
| TK-023 | 3 | Domain | Implement cross-midnight date logic | P0 |
| TK-024 | 3 | Domain | Implement AgendaViewModel | P0 |
| TK-025 | 3 | Domain | Implement reactive UI state | P0 |
| TK-026 | 3 | Testing | Test event business rules | P0 |
| TK-027 | 3 | Domain | Implement in-memory repositories | P0 |
| TK-028 | 4 | Events | Implement event creation form | P0 |
| TK-029 | 4 | Events | Create events from empty time slots | P0 |
| TK-030 | 4 | Events | Implement date and time pickers | P0 |
| TK-031 | 4 | Events | Implement event creation | P0 |
| TK-032 | 4 | Events | Implement event details bottom sheet | P0 |
| TK-033 | 4 | Events | Implement event editing | P0 |
| TK-034 | 4 | Events | Implement event deletion | P0 |
| TK-035 | 4 | Events | Prevent overlapping events | P0 |
| TK-036 | 4 | Events | Support cross-midnight events | P0 |
| TK-037 | 4 | Events | Display cross-midnight event segments | P0 |
| TK-038 | 4 | Testing | Test event management | P0 |
| TK-039 | 5 | Categories | Implement default categories | P0 |
| TK-040 | 5 | Categories | Implement category management screen | P0 |
| TK-041 | 5 | Categories | Implement category creation | P0 |
| TK-042 | 5 | Categories | Implement category color picker | P0 |
| TK-043 | 5 | Categories | Implement category editing | P0 |
| TK-044 | 5 | Categories | Implement category deletion and reassignment | P0 |
| TK-045 | 5 | Categories | Protect fallback category | P0 |
| TK-046 | 5 | Testing | Test category business rules | P0 |
| TK-047 | 6 | Persistence | Validate and configure local storage per platform | P0 |
| TK-048 | 6 | Persistence | Implement storage structures and adapters (DAOs where applicable) | P0 |
| TK-049 | 6 | Persistence | Implement domain and database mapping | P0 |
| TK-050 | 6 | Persistence | Implement persistent repositories | P0 |
| TK-051 | 6 | Persistence | Implement category reassignment transaction | P0 |
| TK-052 | 6 | Settings | Implement settings screen | P0 |
| TK-053 | 6 | Settings | Persist theme preferences locally | P0 |
| TK-054 | 6 | Testing | Test database and repository integration | P0 |
| TK-055 | 7 | Quality | Review accessibility and contrast across platforms | P0 |
| TK-056 | 7 | Quality | Review UI states and error handling | P0 |
| TK-057 | 7 | Testing | Implement critical UI tests | P0 |
| TK-058 | 7 | Quality | Perform final architecture review | P1 |
| TK-059 | 7 | Quality | Configure GitHub Actions CI | P1 |
| TK-060 | 7 | Documentation | Complete README and technical documentation | P0 |
| TK-061 | 7 | Documentation | Prepare application screenshots | P1 |
| TK-062 | 7 | Release | Validate targets (including Safari) and prepare v1.0.0 release | P0 |

## 10. Critical test cases

| Case | Expected |
|---|---|
| 16:00–18:00 and 17:00–19:00 | Reject overlap |
| 16:00–17:00 and 17:00–18:00 | Allow both |
| Friday 22:00 to Saturday 06:00 | One record, both day segments |
| Overnight event ends at 06:00; new event at 05:00 | Reject overlap |
| Ends at 00:00 | No empty next-day segment |
| Edit without changing interval | No self-conflict |
| Blank title or end <= start | Reject |
| “ Gimnasio ” vs “gimnasio” | Reject duplicate |
| Delete category with events / delete Otros | Reassign to Otros / reject deletion |
| Close/reopen or change theme | Restore data and preference |

## 11. Post-MVP candidates

Recurrence (highest future priority), duplication, reminders, weekly view, statistics, widgets, custom icons, drag/resize, export/import, Google Calendar, cloud sync and native iOS. Priorities are provisional.

## 12. Open decisions and next step

Confirm Git settings, public license policy, actual package identifier, final production logo/icon, SDK/dependency versions, accessibility contrast, temporal limits and time-zone policy. These are implementation decisions, not claims of completed work. The starter project has been generated. The user reports Android and web running on the PC and Desktop compiling; Safari on iPhone remains unvalidated. Recheck execution after moving to NTFS and consolidating the project root. No business features or their tests have been implemented.

Next: continue Sprint 1 — TK-002, review pending files in SourceTree and make the initial commit. Keep iPhone validation open without blocking shared development.
