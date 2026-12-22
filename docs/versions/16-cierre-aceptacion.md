# CodeLab — Versión 16: Cierre y prueba de aceptación

## Objetivo
Integrar el trabajo acumulado y validar un recorrido completo de aceptación de la app.

## Cambios
- Nueva prueba E2E `AcceptanceE2ETest` (recorrido: inicio -> catálogo filtrado -> contacto válido -> crear/completar tarea).
- Ajuste visual/accesibilidad final: etiqueta de versión en el pie, nota visible en contacto, estilos de cierre (sombras/bordes) coherentes.
- Se mantienen separadas las suites: JUnit (default), E2E (`-Pe2e`) y TestNG (`-Ptestng`).

## Prueba de aceptación (AcceptanceE2ETest)
| Caso | Qué comprueba |
|---|---|
| recorridoCompleto | Navega portada->cursos (filtro Java), envía contacto válido y crea/completa una tarea. |

## Ejecución
- `.\mvnw.cmd test` — PASS (41 tests JUnit, default).
- `.\mvnw.cmd -Ptestng -Dtest=CourseServiceNGTest test` — PASS (13 ejecuciones TestNG).
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (23 tests E2E).
- Páginas verificadas: `/` `/cursos` `/contacto` `/ruta` `/acerca` = 200, `/no-existe` = 404.
