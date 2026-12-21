# CodeLab — Versión 1: Fundamentos y diseño de pruebas

## Objetivo
Entregar la versión más básica de CodeLab: portada y listado sencillo de cursos, con pruebas de arranque y una base de diseño de pruebas (tipos y criterios de aceptación).

## Alcance de la semana
- Portada (`/`) con presentación de la academia y cursos destacados.
- Listado sencillo de cursos (`/cursos`).
- Prueba de arranque del contexto Spring Boot.
- Documentación de tipos de prueba y criterios de aceptación.

## Tipos de prueba considerados

| Tipo | Propósito | Ejemplo en CodeLab |
|---|---|---|
| Prueba de arranque (smoke) | Verificar que la aplicación levanta y el contexto carga sin errores. | `CodelabApplicationTests.contextLoads()` carga el contexto Spring. |
| Prueba unitaria | Validar la lógica de una clase de forma aislada. | (Planificada v2) reglas de `CourseService`. |
| Prueba de integración | Verificar la colaboración entre capas (controlador, servicio, vista/HTTP). | (Planificada v4) peticiones HTTP a rutas del catálogo. |
| Prueba funcional / E2E | Validar flujos reales de usuario en el navegador. | (Planificada v6+) recorrido por catálogo y formularios. |
| Prueba de regresión | Asegurar que cambios nuevos no rompen lo existente. | Reejecución de la suite en cada versión. |

## Criterios de aceptación (Semana 1)

1. **CA-01 — La aplicación arranca:** al ejecutar la app, el contexto de Spring Boot carga sin errores.
2. **CA-02 — Portada visible:** al acceder a `/` se muestra la portada con el nombre "CodeLab" y un enlace al listado de cursos.
3. **CA-03 — Listado de cursos:** al acceder a `/cursos` se muestra un listado sencillo con al menos 3 cursos (nombre, nivel y descripción).
4. **CA-04 — Navegación básica:** desde la portada se puede navegar al listado de cursos.
5. **CA-05 — Pruebas en verde:** la prueba de arranque se ejecuta con éxito mediante `./mvnw.cmd test`.

## Notas
- Esta versión es la base mínima. Las funcionalidades (filtros, detalle, tareas, contacto, etc.) y las capas de prueba se incorporan en las versiones siguientes según el plan de 16 semanas.
