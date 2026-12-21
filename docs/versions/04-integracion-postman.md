# CodeLab — Versión 4: Integración y Postman

## Objetivo
Completar la navegación y páginas informativas, y agregar pruebas de integración web (MockMvc) más una colección Postman ejecutable.

## Alcance de la semana
- Páginas nuevas: Ruta (`/ruta`), Acerca (`/acerca`) y página 404 amigable.
- Navegación responsive con menú móvil (JS) y enlace “Saltar al contenido”.
- Controlador de error personalizado para servir la plantilla 404 en HTML.
- Pruebas de integración/controlador con `@WebMvcTest` para páginas principales.
- Colección Postman (`postman/CodeLab.postman_collection.json`) con 8 peticiones y 16 aserciones.

## Casos de prueba (MockMvc)
| Caso | Qué comprueba |
|---|---|
| GET / | La portada responde 200 y renderiza la vista `index`. |
| GET /cursos | El catálogo responde 200 con modelo `courses` y `niveles`. |
| GET /ruta | La ruta responde 200. |
| GET /acerca | La página acerca responde 200. |

## Colección Postman
Peticiones: Home, Cursos, Cursos filtro q=java, Cursos filtro nivel=Inicial, Ruta, Acerca, Contacto, 404.
Cada una valida código de estado y contenido esperado (total 16 tests).

## Ejecución
- `.\mvnw.cmd test`
- Newman (app corriendo): `npx --yes newman run postman/CodeLab.postman_collection.json --env-var baseUrl=http://localhost:8080`
