# CodeLab — Versión 10: Localizadores avanzados

## Objetivo
Usar localizadores más precisos y robustos: XPath relativo, XPath por texto, CSS avanzado, colecciones y ejes (ancestor/following-sibling).

## Cambios
- Mejora visual/HTML ligera: cabecera con indicador de sección activa, pie refinado, contraste y detalles de navegación.
- Se mantienen ids y textos usados por pruebas previas.

## Casos E2E (AdvancedLocatorsE2ETest)
| Caso | Qué comprueba |
|---|---|
| xpathRelativoYTexto | Localiza h1 por texto exacto con XPath y obtiene colección de títulos de cards. |
| cssAvanzadoYColeccion | Usa CSS por atributo (`input[name='q'][type='search']`), recorre badges y selecciona primer card con `:first-of-type`. |
| xpathAxesYNavegacion | Usa relación label/input (following-sibling), sube al form con `ancestor` y verifica link activo con `a[aria-current='page']`. |

## Ejecución
- `.\mvnw.cmd test` — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — PASS (12 tests E2E).
