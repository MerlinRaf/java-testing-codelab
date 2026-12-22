# CodeLab — Versión 9: Interacciones web

## Objetivo
Practicar interacciones reales de usuario: escribir en formularios, validar errores, ver contador y gestionar tareas (crear/completar/eliminar).

## Cambios (HTML/CSS/JS + accesibilidad)
- Contacto: contador de caracteres en vivo (`#mensaje-count` con `aria-live="polite"`), `aria-describedby` en campos, `autocomplete`/`inputmode`, resumen de error con `role="alert"` y enfoque automático.
- JS (`app.js`): contador de mensaje + enfoque automático de alertas visibles.
- Estilos: foco visible reforzado (`:focus-visible`), estados hover/active, tarjetas y detalles con mejor respuesta visual.
- Gestor de tareas: flujo de crear/completar/eliminar probado end-to-end.

## Casos E2E (InteractionsE2ETest)
| Caso | Qué comprueba |
|---|---|
| contadorMensaje | Al escribir en mensaje, el contador cambia (ej. "12 / 500"). |
| contactoInvalidoMuestraError | Envío inválido muestra resumen de error y conserva el nombre escrito. |
| tareasCrearCompletarEliminar | Crea una tarea, la marca completada y la elimina (flujo completo). |

## Ejecución
- `.\mvnw.cmd test` — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (incluye Smoke + Locators + Interactions).
