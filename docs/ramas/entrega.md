# Rama de entrega

Esta rama reúne el material listo para presentar.

## Checklist de entrega
- Código en `main` / `version/16` con las 16 versiones documentadas en `docs/versions/`.
- README con pasos de ejecución y cifras reales de pruebas.
- Evidencia manual pendiente (solo usuario): ejecutar/grabar la suite `selenium-ide/codelab.side` en Selenium IDE y guardar evidencia.

## Cómo verificar rápido
- `./mvnw.cmd test`
- `./mvnw.cmd -Ptestng -Dtest=CourseServiceNGTest test`
- `./mvnw.cmd test -Pe2e -Dheadless=true -Dbrowser=chrome`
- Levantar la app: `./mvnw.cmd spring-boot:run` y abrir http://localhost:8080
