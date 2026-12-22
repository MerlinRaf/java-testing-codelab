# CodeLab — Versión 14: TestNG y DataProvider

## Objetivo
Demostrar pruebas parametrizadas con TestNG usando `@DataProvider`, separadas de la suite JUnit.

## Cambios
- Dependencia `testng` (scope test) y perfil Maven `testng` (provider surefire-testng 3.5.4).
- Nueva clase `CourseServiceNGTest` (13 ejecuciones) con DataProviders para búsquedas, slugs y valores inválidos.
- La suite JUnit por defecto excluye `*NGTest.java`; la suite TestNG se ejecuta con `-Ptestng`.

## Casos (TestNG + DataProvider)
| DataProvider | Ejecuciones | Qué comprueba |
|---|---:|---|
| busquedas | 5 | `search(q,nivel)` devuelve la cantidad esperada (incluye filtro por nivel Intermedio = 2). |
| slugs | 4 | `findBySlug` encuentra/excluye slugs conocidos. |
| invalidos | 3 | `findBySlug` con vacío/espacios/null devuelve vacío. |
| (sin provider) | 1 | `niveles()` devuelve 3 niveles. |

## Ejecución
- `.\mvnw.cmd test` — PASS (JUnit, excluye *NGTest).
- `.\mvnw.cmd -Ptestng -Dtest=CourseServiceNGTest test` — PASS (13 tests).
