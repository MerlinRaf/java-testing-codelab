# CodeLab — Versión 7: WebDriver y Cross Browser

## Objetivo
Automatizar pruebas E2E con Selenium WebDriver 4 ejecutables en Chrome, Edge y Firefox (con drivers gestionados por Selenium Manager) y modo headless para CI.

## Qué se hizo
- Se agregó dependencia `selenium-java` y perfil Maven `e2e` (las pruebas E2E se ejecutan con `-Pe2e`).
- `BaseE2ETest`: levanta la app en puerto aleatorio (`@SpringBootTest`), configura navegador por `-Dbrowser=chrome|edge|firefox` y modo `-Dheadless=true/false`.
- `SmokeE2ETest`: 3 casos E2E (portada carga, catálogo filtra por texto, contacto envía formulario válido).

## Casos de prueba (en simple)
| Caso | Qué comprueba |
|---|---|
| homeCarga | La portada abre y muestra el título CodeLab y el H1. |
| catalogoFiltra | En /cursos se puede escribir "Java", filtrar y ver resultados. |
| contactoEnvia | En /contacto se envía un formulario válido y aparece el mensaje de gracias. |

## Ejecución
- `.\mvnw.cmd test` (suite normal, excluye e2e)
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome`
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=edge`
- `.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=firefox` (requiere Firefox instalado)

## Notas
- Selenium Manager (incluido en Selenium 4) resuelve el driver automáticamente.
- Firefox no estaba instalado en el entorno al momento de la ejecución; Chrome y Edge sí.
