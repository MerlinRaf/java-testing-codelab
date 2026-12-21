# CodeLab — Versión 8: Localizadores y elementos web

## Objetivo
Practicar localización de elementos del catálogo usando id, name, CSS, XPath y linkText.

## Cambios
- Catálogo con ids/atributos estables para pruebas: `#q`, `#nivel`, `#btn-filtrar`, `#results-count`, `#catalogo-titulo`.
- Aviso de filtro activo visible y `aria-current` en el badge de nivel activo.
- Mejora visual acumulativa: tipografía/espaciado más cuidado y jerarquía más clara.

## Casos E2E nuevos (LocatorsE2ETest)
| Caso | Localizadores usados | Qué comprueba |
|---|---|---|
| localizaPorIdNameCss | id, name, cssSelector | El input de búsqueda se encuentra por id/name/css y el botón filtrar está habilitado. |
| localizaFiltroYNavega | id, cssSelector, xpath, linkText | Selecciona nivel, filtra con XPath, verifica contador y usa linkText "Quitar filtro". |
| localizaPorLinkText | linkText, partialLinkText | Navega por "Ver todos" y por enlace parcial "Contact". |

## Ejecución
- `.\mvnw.cmd test` (suite normal) — PASS.
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` — 6 tests PASS (Smoke + Locators).
