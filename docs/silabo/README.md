# Sílabo / Resumen de 16 semanas — CodeLab

Resumen breve de lo trabajado en cada versión (una rama por semana).

| Semana | Versión | Tema | Qué se hizo |
|---:|---|---|---|
| 1 | v01 | Fundamentos | Base del proyecto Spring Boot + Thymeleaf (portada/cursos) y primera prueba de humo. |
| 2 | v02 | Diseño de pruebas unitarias | `CourseService` con búsqueda/filtros y pruebas unitarias (particiones/valores límite). |
| 3 | v03 | JUnit + Mockito | Gestor de tareas y formulario de contacto con validación; pruebas JUnit/Mockito. |
| 4 | v04 | Integración + Postman | Páginas ruta/acerca/404, pruebas MockMvc y colección Postman. |
| 5 | v05 | Newman | Automatización de la colección Postman con Newman (script npm). |
| 6 | v06 | Selenium IDE | Proyecto `.side` con recorrido base, corregido para Firefox y ejecutado sin fallos. |
| 7 | v07 | WebDriver cross-browser | E2E con Selenium WebDriver (Chrome/Edge/Firefox) y perfil Maven `e2e`. |
| 8 | v08 | Localizadores | Localizadores estables (id/name/css/xpath) y pruebas E2E de catálogo. |
| 9 | v09 | Interacciones | Contador de mensaje, validaciones visibles, flujo de tareas y mejoras de accesibilidad. |
| 10 | v10 | Localizadores avanzados | XPath axes/CSS avanzados y casos E2E adicionales. |
| 11 | v11 | Esperas explícitas | `WebDriverWait`/ExpectedConditions y componente con carga diferida. |
| 12 | v12 | Excepciones y diagnóstico | Manejo de `NoSuchElementException`, capturas/HTML de evidencia ante fallos. |
| 13 | v13 | Page Object Model | Refactor E2E a Page Objects (`HomePage`, `CursosPage`, `ContactoPage`). |
| 14 | v14 | TestNG + DataProvider | Pruebas parametrizadas con TestNG DataProvider (suite separada de JUnit). |
| 15 | v15 | Base de datos H2 + JDBC | H2 en memoria, `JdbcTemplate`/repositorio y pruebas SQL reales. |
| 16 | v16 | Cierre y aceptación | Detalle de curso (slug, temario, inscripción simulada, compartir), 500 amigable, JSON-LD/metadatos, tira de calidad, scroll-lock menú y estilos de impresión; prueba de aceptación E2E. |

**Notas**
- Repositorio en GitHub: https://github.com/MerlinRaf/java-testing-codelab (enlace en pie y README, con aviso de pestaña nueva).
- Selenium IDE (v06): suite ejecutada en Firefox sin fallos tras la corrección con `executeScript`.
