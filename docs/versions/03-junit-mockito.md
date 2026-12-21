# CodeLab — Versión 3: JUnit 5 y Mockito

## Objetivo
Añadir el gestor de tareas y el formulario de contacto, y cubrir su lógica con pruebas unitarias (JUnit 5) y pruebas de controlador aislando dependencias con Mockito.

## Alcance de la semana
- Gestor de tareas en la portada: crear, completar y eliminar (validación de título obligatorio).
- Página de contacto con formulario validado (nombre, correo, mensaje mínimo 10 caracteres).
- Servicio `TaskService` con validaciones y manejo de excepciones.
- Pruebas unitarias de servicios (`TaskService`, `ContactService`).
- Pruebas de controlador `ContactController` con `@WebMvcTest` y `@MockitoBean` (Mockito) para aislar el servicio.

## Casos de prueba (en palabras simples)

### `TaskServiceTest` (JUnit 5)
| Caso | Qué comprueba (en simple) |
|---|---|
| Crear tarea válida | Al crear una tarea con título, se guarda pendiente y aparece en la lista. |
| Título con espacios | Se recortan espacios al inicio/fin antes de guardar. |
| Título vacío | Se rechaza con error "El título de la tarea es obligatorio." y no se guarda nada. |
| Título nulo | También se rechaza con la misma excepción. |
| Toggle cambia estado | Marcar una tarea alterna entre completada y pendiente. |
| Toggle inexistente | Si el id no existe, lanza "Tarea no encontrada.". |
| Eliminar existente | La tarea se quita de la lista. |
| Eliminar inexistente | Si el id no existe, lanza "Tarea no encontrada.". |

### `ContactServiceTest` (JUnit 5)
| Caso | Qué comprueba (en simple) |
|---|---|
| Formulario válido | No lanza excepción al aceptar un formulario correcto. |
| Formulario nulo | Lanza "El formulario es requerido.". |

### `ContactControllerTest` (@WebMvcTest + Mockito)
| Caso | Qué comprueba (en simple) |
|---|---|
| GET /contacto | Muestra la página de contacto con el formulario vacío. |
| POST válido | Redirige con mensaje de éxito y llama al servicio (se verifica con Mockito). |
| POST inválido (nombre vacío, correo malo, mensaje corto) | Redirige con errores de validación y NO llama al servicio (verify never). |
| POST correo vacío | Muestra error de validación y NO llama al servicio. |

## Nota técnica
Spring Boot 4 reorganizó los módulos de test: `@WebMvcTest` se importa desde `org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest` y `@MockitoBean` desde `org.springframework.test.context.bean.override.mockito.MockitoBean`.

## Ejecución
- `.\mvnw.cmd test` (incluye contexto + CourseServiceTest + TaskServiceTest + ContactServiceTest + ContactControllerTest).
