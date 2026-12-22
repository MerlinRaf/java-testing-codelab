# CodeLab — Versión 15: Base de datos H2 y JDBC

## Objetivo
Conectar CodeLab a una base de datos en memoria (H2) y validar operaciones reales con SQL usando `JdbcTemplate`.

## Cambios
- Dependencias: `spring-boot-starter-jdbc` + `com.h2database:h2` (runtime).
- Configuración H2 en memoria en `application.properties` y `schema.sql` (tabla `contactos`).
- Nuevo `ContactRepository` (JdbcTemplate): `save`, `count`, `findAll`, `deleteAll`.
- `ContactService` ahora guarda el contacto válido en la BD.
- `ContactServiceTest` actualizado a Mockito (verifica que se guarda).
- Nuevo `ContactRepositoryTest` (`@SpringBootTest`) con H2 real.

## Casos de prueba (ContactRepositoryTest)
| Caso | Qué comprueba |
|---|---|
| saveAndFindAll | Inserta un contacto y lo lista (CRUD básico). |
| nombreNulo_falla | La restricción NOT NULL impide insertar nombre nulo. |
| consultaPorCorreo | Consulta SQL con `WHERE correo = ?` devuelve el registro esperado. |

## Ejecución
- `.\mvnw.cmd test` — PASS (41 tests, incluye los 3 de repositorio H2).
