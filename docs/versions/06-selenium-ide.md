# CodeLab — Versión 6: Pruebas con Selenium IDE

## Objetivo
Registrar un recorrido funcional grabado en Selenium IDE antes de programar la misma lógica con WebDriver.

## Qué se hizo
- Se creó el proyecto Selenium IDE `selenium-ide/codelab.side`.
- Caso incluido: "Recorrido catálogo y contacto" (abrir portada, ir a cursos, buscar "Java", filtrar, ir a contacto, completar formulario y verificar mensaje de éxito).

## Corrección para Firefox (`initKeyEvent is not a function`)
Al ejecutar la suite en Firefox, los comandos `type` / `sendKeys` de Selenium IDE fallan con `initKeyEvent is not a function` (incompatibilidad del sintetizador de eventos de teclado de la extensión con Firefox).

Se reemplazaron **todos** los comandos `type` (4: `#q`, `#nombre`, `#correo`, `#mensaje`) por `executeScript`, que asigna `el.value` directamente y despacha los eventos `input` y `change` con `new Event(..., { bubbles: true })`:

```javascript
var el=document.querySelector('#q');
el.value='Java';
el.dispatchEvent(new Event('input',{bubbles:true}));
el.dispatchEvent(new Event('change',{bubbles:true}));
```

El evento `input` mantiene activos los comportamientos de la app (contador de caracteres en vivo y validaciones), y `change` preserva la semántica de formulario. Los selectores de clic también se estabilizaron a `id=btn-filtrar` e `id=btn-enviar-contacto`.

Se agregaron comprobaciones (`assert`) para verificar el estado antes y después de cada interacción:
- `assertValue` sobre `#q`, `#nombre`, `#correo` y `#mensaje` (confirma que `executeScript` asignó el valor).
- `assertText` sobre `#results-count` (`2 curso(s) encontrado(s)`) tras filtrar.
- `assertText` sobre `#mensaje-count` (`33 / 500`), que confirma que se despachó `input`.
- `assertText` sobre `#contact-success` al final (confirmación del envío).

El proyecto quedó con 16 comandos, sin `type` ni `sendKeys`, y válido como JSON/JS.

## Cómo ejecutarlo (requiere acción manual)
1. Instalar la extensión Selenium IDE en Chrome/Edge/Firefox.
2. Levantar la app: `.\mvnw.cmd spring-boot:run`.
3. Abrir `selenium-ide/codelab.side` en Selenium IDE.
4. Ejecutar la suite "Suite básica".

## Pendiente (requiere acción tuya)
- **Grabar/ejecutar el recorrido en Selenium IDE** y guardar evidencia (captura o export). No se puede ejecutar Selenium IDE desde esta terminal (es una extensión de navegador con UI).
