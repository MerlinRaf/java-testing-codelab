# Rama de desarrollo

Esta rama se usa para integrar cambios antes de la entrega final.

## Cómo trabajar
- Crear cambios sobre una rama de semana (`version/NN`) o desde `main` según el caso.
- Ejecutar pruebas locales antes de integrar:
  - `./mvnw.cmd test` (JUnit por defecto)
  - `./mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome` (E2E)
  - `./mvnw.cmd -Ptestng -Dtest=CourseServiceNGTest test` (TestNG)
- Mantener las suites separadas (JUnit / E2E / TestNG) y no deshabilitar pruebas.

## Criterio de integración
- La app levanta y las páginas principales responden 200 (`/`, `/cursos`, `/contacto`, `/ruta`, `/acerca`) y `/no-existe` responde 404.
- Las pruebas relevantes pasan y se documenta el resultado en `docs/versions/`.
