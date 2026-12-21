# CodeLab — Versión 2: Diseño de pruebas unitarias

## Objetivo
Completar el catálogo funcional y crear una suite unitaria del servicio de cursos (`CourseService`) aplicando técnicas de diseño de pruebas: **particiones de equivalencia**, **valores límite** y **caminos**.

## Alcance de la semana
- Catálogo funcional con búsqueda por texto y filtro por nivel (`/cursos?q=...&nivel=...`).
- Servicio `CourseService` con: `findAll()`, `search(query, nivel)`, `findBySlug(slug)`, `niveles()`.
- Pruebas unitarias con JUnit 5 sobre `CourseService` (sin levantar Spring).
- Documentación de cada caso de prueba en palabras simples.

## Cómo ejecutar las pruebas
```powershell
.\mvnw.cmd test
```

## Casos de prueba (en palabras simples)

### `findAll()` — listado base

| Caso | Tipo | Qué comprueba (en simple) | Resultado esperado |
|---|---|---|---|
| `findAll_devuelveTodosLosCursos` | Caso base | Al pedir todos los cursos, el catálogo trae los 4 cursos iniciales. | Lista con 4 cursos. |
| `findAll_devuelveCopiaDefensiva` | Robustez / camino defensivo | Si alguien modifica la lista que devolvió el servicio, eso no debe dañar el catálogo interno. | Después de limpiar la lista devuelta, una nueva llamada sigue devolviendo 4 cursos. |

### `search(query, nivel)` — búsqueda y filtros

**Particiones de equivalencia (query):** (a) vacío/nulo/espacios = sin filtro; (b) texto que coincide por nombre; (c) texto que coincide por descripción; (d) texto que coincide por instructor; (e) texto que no coincide con nada.  
**Particiones de equivalencia (nivel):** (a) vacío/nulo = todos; (b) nivel existente; (c) nivel inexistente.  
**Valores límite:** `""` (cadena vacía), `null`, `"   "` (solo espacios), diferencia de mayúsculas/minúsculas.  
**Caminos:** solo query, solo nivel, ambos filtros a la vez, ambos con intersección vacía.

| Caso | Tipo | Qué comprueba (en simple) | Resultado esperado |
|---|---|---|---|
| `search_sinFiltros_devuelveTodoOrdenadoPorNombre` | Valor límite (vacío) + camino "sin filtros" | Si no escribo nada y no elijo nivel, deben aparecer todos los cursos ordenados por nombre. | 4 cursos, orden alfabético por nombre. |
| `search_queryYNivelNulos_noFallaYDevuelveTodo` | Valor límite (null) | Si la búsqueda llega como `null` (por ejemplo, parámetro ausente), el sistema no debe fallar y debe mostrar todo. | 4 cursos. |
| `search_queryConEspacios_filtraComoVacio` | Valor límite (espacios) | Si escribo solo espacios, se debe tratar como "no busqué nada". | 4 cursos. |
| `search_porNombreSinImportarMayusculas` | Partición "coincide por nombre" + límite de formato | Buscar "java" en minúsculas debe encontrar cursos cuyo nombre contiene "Java". | Devuelve cursos que contienen "java" en el nombre. |
| `search_porDescripcion_encuentraCurso` | Camino "coincide por descripción" | Si la palabra no está en el nombre pero sí en la descripción, igual debe encontrar el curso. | 1 curso: "Spring Boot Web" (contiene "Thymeleaf" en la descripción). |
| `search_porInstructor_encuentraCurso` | Camino "coincide por instructor" | Si busco el nombre del instructor, debe encontrar su curso. | 1 curso: "Testing automatizado con Java" (instructora Marta). |
| `search_sinCoincidencias_devuelveListaVacia` | Partición "sin coincidencia" | Si busco algo que no existe, la lista debe quedar vacía (sin errores). | Lista vacía. |
| `search_porNivelExacto` | Partición "nivel existente" | Al filtrar por "Inicial" solo deben salir cursos de nivel Inicial. | 1 curso, nivel "Inicial". |
| `search_porNivelIgnoraMayusculas` | Valor límite de formato (mayúsculas) | Filtrar por "intermedio" en minúsculas debe funcionar igual que "Intermedio". | 2 cursos, ambos de nivel Intermedio. |
| `search_nivelInexistente_devuelveVacio` | Partición "nivel inexistente" | Si pido un nivel que no existe, no debe devolver cursos. | Lista vacía. |
| `search_combinaQueryYNivel` | Camino combinado (ambos filtros, con resultado) | Buscar "java" y además filtrar por "Intermedio" debe devolver solo los que cumplen las dos cosas. | 1 curso: "Testing automatizado con Java". |
| `search_combinaQueryYNivel_sinResultados` | Camino combinado (ambos filtros, sin intersección) | Si la palabra coincide con un curso pero el nivel no, el resultado debe ser vacío. | Lista vacía. |

### `findBySlug(slug)` — búsqueda por identificador

**Particiones:** slug existente, slug inexistente.  
**Valores límite:** `null`, `""` (cadena vacía).

| Caso | Tipo | Qué comprueba (en simple) | Resultado esperado |
|---|---|---|---|
| `findBySlug_existente_devuelveCurso` | Partición válida | Con un slug que sí existe, debe devolver el curso correcto. | Optional con "Spring Boot Web". |
| `findBySlug_inexistente_devuelveVacio` | Partición inválida | Con un slug que no existe, no debe fallar ni inventar datos. | Optional vacío. |
| `findBySlug_nulo_devuelveVacio` | Valor límite (null) | Si el slug llega nulo, debe responder vacío sin lanzar error. | Optional vacío. |
| `findBySlug_vacio_devuelveVacio` | Valor límite (vacío) | Si el slug llega vacío, debe responder vacío. | Optional vacío. |

### `niveles()` — lista de niveles

| Caso | Tipo | Qué comprueba (en simple) | Resultado esperado |
|---|---|---|---|
| `niveles_devuelveSinDuplicadosYOrdenados` | Caso base + deduplicación | Los niveles deben listarse una sola vez y en orden alfabético. | `[Avanzado, Inicial, Intermedio]`. |

## Resumen
- Total de casos de prueba unitarios del servicio: **19** (más 1 prueba de arranque del contexto = 20 pruebas en la suite).
- Técnicas aplicadas: particiones de equivalencia, valores límite (`null`, vacío, espacios, mayúsculas/minúsculas) y caminos (por nombre/descripción/instructor, combinación de filtros, copia defensiva).
