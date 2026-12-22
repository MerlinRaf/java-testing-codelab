# CodeLab — Versión 11: Sincronización y esperas

## Objetivo
Eliminar esperas frágiles y usar esperas explícitas (`WebDriverWait` + `ExpectedConditions`) para sincronizarse con la UI.

## Cambios
- Portada: botón "Ver recomendación" que muestra un consejo tras una pequeña demora (simula contenido diferido) con `aria-expanded` y `aria-live`.
- CSS: transiciones suaves en tarjetas/botones/inputs y respeto a `prefers-reduced-motion`.
- Las pruebas E2E usan esperas explícitas (visibilidad, clickeable, texto presente, URL contiene).

## Casos E2E (WaitsE2ETest)
| Caso | Qué comprueba |
|---|---|
| recomendacionApareceConEspera | Tras clic, espera a que el consejo sea visible y valida texto/aria-expanded. |
| contadorSeActualiza | Espera a que el contador cambie a "18 / 500" después de escribir. |
| catalogoMuestraConteoTrasFiltro | Filtra "Testing" y espera URL + conteo visible. |

## Ejecución
- `.\mvnw.cmd test` — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (15 tests E2E).
