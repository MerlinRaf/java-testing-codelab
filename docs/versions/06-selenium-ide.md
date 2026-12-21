# CodeLab — Versión 6: Pruebas con Selenium IDE

## Objetivo
Registrar un recorrido funcional grabado en Selenium IDE antes de programar la misma lógica con WebDriver.

## Qué se hizo
- Se creó el proyecto Selenium IDE `selenium-ide/codelab.side`.
- Caso incluido: "Recorrido catálogo y contacto" (abrir portada, ir a cursos, buscar "Java", filtrar, ir a contacto, completar formulario y verificar mensaje de éxito).

## Cómo ejecutarlo (requiere acción manual)
1. Instalar la extensión Selenium IDE en Chrome/Edge/Firefox.
2. Levantar la app: `.\mvnw.cmd spring-boot:run`.
3. Abrir `selenium-ide/codelab.side` en Selenium IDE.
4. Ejecutar la suite "Suite básica".

## Pendiente (requiere acción tuya)
- **Grabar/ejecutar el recorrido en Selenium IDE** y guardar evidencia (captura o export). No se puede ejecutar Selenium IDE desde esta terminal (es una extensión de navegador con UI).
