# CodeLab — Versión 13: Page Object Model (POM)

## Objetivo
Refactorizar E2E para separar "qué hace la prueba" de "cómo encuentra los elementos" usando Page Objects.

## Cambios
- Nuevos Page Objects: `BasePage`, `HomePage`, `CursosPage`, `ContactoPage` en `src/test/java/com/codelab/e2e/pages/`.
- Nueva prueba E2E `PomFlowE2ETest` que usa los Page Objects (catálogo, contacto válido/inválido, flujo de tareas).
- Mejora visual pequeña: sistema de radios/sombras consistente (v13) sin romper selectores.
- Se mantienen las pruebas E2E anteriores (no se borran).

## Casos E2E (PomFlowE2ETest)
| Caso | Qué comprueba |
|---|---|
| flujoCatalogo | Desde portada navega a cursos y filtra "Java". |
| contactoValido | Envío de contacto válido muestra confirmación. |
| contactoInvalido | Envío inválido muestra error y conserva nombre. |
| flujoTareas | Crea, completa y elimina una tarea usando HomePage. |

## Ejecución
- `.\mvnw.cmd test` — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (22 tests E2E).
