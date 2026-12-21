# CodeLab — Versión 5: Automatización con Newman

## Objetivo
Hacer reproducible la ejecución de la colección Postman con Newman, generando un reporte para entrega/CI.

## Qué se hizo
- Se reutiliza la colección `postman/CodeLab.postman_collection.json` (8 peticiones, 16 aserciones).
- Se agregó `package.json` con el script `test:api` para ejecutar Newman de forma consistente.
- Comando de ejecución (con la app corriendo en localhost:8080):
  - `npm run test:api`
  - o `npx --yes newman run postman/CodeLab.postman_collection.json --env-var baseUrl=http://localhost:8080 --reporters cli`

## Casos cubiertos por la colección
1. Home responde 200 y contiene "CodeLab".
2. Cursos responde 200 y muestra contador de resultados.
3. Filtro `q=java` responde 200 y contiene "java".
4. Filtro `nivel=Inicial` responde 200 y contiene "Inicial".
5. Ruta responde 200 y contiene "Ruta de aprendizaje".
6. Acerca responde 200 y contiene "Sobre CodeLab".
7. Contacto responde 200 y contiene el formulario.
8. Ruta inexistente responde 404 con la página 404 amigable.

## Nota
Newman requiere Node.js (disponible) y la aplicación levantada. La ejecución real se hizo en esta semana (ver salida registrada en el informe de entrega).
