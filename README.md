# CodeLab — Java Testing

Proyecto de academia web (Spring Boot + Thymeleaf) desarrollado semana a semana (v01-v16) para practicar pruebas.

**Repositorio:** [https://github.com/MerlinRaf/java-testing-codelab](https://github.com/MerlinRaf/java-testing-codelab) *(se abre en una pestaña nueva)*.

## Requisitos
- Java 21 (probado con Eclipse Adoptium JDK 21)
- Maven Wrapper incluido (`mvnw.cmd` en Windows)
- Navegadores para E2E (opcional): Chrome / Edge / Firefox
- Edge WebDriver (si se usa Edge): `C:\drivers\msedgedriver.exe`

## Ejecutar la web
En Windows (PowerShell), desde la raíz del proyecto:

```powershell
$env:JAVA_HOME="C:\Users\ASUS\AppData\Local\Programs\Eclipse Adoptium\jdk-21.0.9.10-hotspot"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\mvnw.cmd spring-boot:run
```

Luego abrir: http://localhost:8080

Páginas: `/` `/cursos` `/cursos/{slug}` `/ruta` `/acerca` `/contacto` (con preguntas frecuentes y JSON-LD `FAQPage`), además de 404 y 500 amigables en errores. La portada incluye la tira de calidad, y las páginas publican metadatos sociales (Open Graph / Twitter) y JSON-LD (`Organization`, `WebSite`, `WebPage`, `CollectionPage`, `Course`, `BreadcrumbList`, `ItemList`, `AboutPage`, `ContactPage`, `FAQPage`). CSS versionado (`estilos.css?v=16`) con `Cache-Control: no-cache`, menú móvil con bloqueo de scroll y estilos de impresión.

## Ejecutar pruebas (cifras reales, verificadas en `version/16` / `main`)

> Cifras reales obtenidas en este repo (Windows, JDK 21, Spring Boot 4.2.0). No se agregaron pruebas artificiales para igualar cifras del informe.

### 1) JUnit (suite por defecto)
```powershell
.\mvnw.cmd test
```
- Resultado real: **BUILD SUCCESS** — Tests run: **47**, Failures: 0, Errors: 0, Skipped: 0.

### 2) TestNG + DataProvider (suite separada)
```powershell
.\mvnw.cmd test -Ptestng
```
- Resultado real: **BUILD SUCCESS** — Tests run: **13**, Failures: 0, Errors: 0, Skipped: 0 (`CourseServiceNGTest`).

### 3) E2E Selenium (WebDriver, suite separada)
```powershell
.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome
.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=edge "-DedgeDriverPath=C:\drivers\msedgedriver.exe"
.\mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=firefox
```
- Resultado real (Chrome headless): **BUILD SUCCESS** — Tests run: **26**, Failures: 0, Errors: 0, Skipped: 0.
- Resultado real (Edge headless, driver `C:\drivers\msedgedriver.exe`): **BUILD SUCCESS** — Tests run: **26**, Failures: 0, Errors: 0, Skipped: 0.
- Resultado real (Firefox headless): **BUILD SUCCESS** — Tests run: **26**, Failures: 0, Errors: 0, Skipped: 0.

### 4) API (Newman / Postman)
Colección: `postman/CodeLab.postman_collection.json` (8 requests, 16 assertions).
```powershell
cmd /c "npx --yes newman run postman/CodeLab.postman_collection.json --env-var baseUrl=http://localhost:8080"
```
- Resultado real: **8 requests, 16 assertions, 0 failures** (con la app en `http://localhost:8080`).

## Documentación
- `docs/versions/01-fundamentos.md` … `16-proyecto-final.md`: evolución semanal.
- `docs/silabo/README.md`: resumen de las 16 semanas.
- `docs/ramas/desarrollo.md` y `docs/ramas/entrega.md`: guías de integración y entrega.

## Notas
- Las suites están separadas: JUnit (default, excluye `e2e` y `*NGTest`), E2E (`-Pe2e`), TestNG (`-Ptestng`).
- Enlace a GitHub: incluido en el pie, ficha de curso, metadatos `Organization.sameAs` y este README (con aviso de apertura en pestaña nueva).
- Selenium IDE (semana 6): `selenium-ide/codelab.side` ejecutada en Firefox sin fallos tras reemplazar `type`/`sendKeys` por `executeScript`.
- Sin `git push` automático.
