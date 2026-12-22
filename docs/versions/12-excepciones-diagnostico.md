# CodeLab — Versión 12: Manejo de excepciones y diagnóstico

## Objetivo
Manejar fallos controlados en pruebas E2E y dejar evidencia útil (captura + HTML) para diagnóstico.

## Cambios
- `BaseE2ETest`: se agregó `saveEvidence(name)` y un `TestWatcher` que guarda captura+HTML cuando una prueba falla (y opcionalmente siempre con `-Devidence.always=true`).
- CSS: mejoras visibles para alertas de error/éxito y estados vacíos.
- No se desactivaron pruebas; se agregaron casos que validan el manejo de errores.

## Casos E2E (DiagnosticsE2ETest)
| Caso | Qué comprueba |
|---|---|
| noSuchElementControlado | Captura `NoSuchElementException` con `assertThrows` y guarda evidencia. |
| contactoInvalidoGeneraDiagnostico | Envío inválido muestra errores, conserva datos y guarda evidencia. |
| pagina404Amigable | La ruta inexistente muestra 404 amigable y permite volver al inicio. |

## Ejecución
- `.\mvnw.cmd test` — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (18 tests E2E).
- Evidencias guardadas en `target/e2e-evidence/` cuando se invoca `saveEvidence` o ante fallos.
