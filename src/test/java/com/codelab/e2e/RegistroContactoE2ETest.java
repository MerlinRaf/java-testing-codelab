package com.codelab.e2e;

import com.codelab.e2e.pages.ContactoPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Pruebas con base de datos: se registra desde la pantalla y se verifica en H2. */
class RegistroContactoE2ETest extends BaseE2ETest {

    @Autowired
    private JdbcTemplate jdbc;

    // Correo del registro creado por la prueba, para borrarlo al terminar
    private String correoCreado;

    @ParameterizedTest(name = "registro válido: {0}")
    @CsvSource({
            "Prueba Uno, uno@prueba.com, Mensaje de prueba numero uno",
            "Prueba Dos, dos@prueba.com, Mensaje de prueba numero dos"
    })
    void registroValidoSeGuardaEnLaBase(String nombre, String correo, String mensaje) {
        correoCreado = correo;
        int antes = contarContactos();

        ContactoPage pagina = new ContactoPage(driver, wait, baseUrl).open();
        pagina.fill(nombre, correo, mensaje).submit();

        // 1. Verificar en la pantalla
        assertTrue(pagina.successText().contains("Tu mensaje fue recibido"));

        // 2. Verificar en la base de datos
        assertEquals(antes + 1, contarContactos());
        Map<String, Object> fila = jdbc.queryForMap(
                "SELECT nombre, mensaje FROM contactos WHERE correo = ?", correo);
        assertEquals(nombre, fila.get("nombre"));
        assertEquals(mensaje, fila.get("mensaje"));
    }

    @ParameterizedTest(name = "registro inválido: {0}")
    @CsvSource({
            "sin nombre,    '',     ok@prueba.com, Mensaje de prueba valido",
            "correo malo,   Prueba, correo-malo,   Mensaje de prueba valido",
            "mensaje corto, Prueba, ok@prueba.com, corto",
            "todo vacio,    '',     '',            ''"
    })
    void registroInvalidoNoSeGuarda(String caso, String nombre, String correo, String mensaje) {
        int antes = contarContactos();

        ContactoPage pagina = new ContactoPage(driver, wait, baseUrl).open();
        pagina.fill(nombre, correo, mensaje).submit();

        assertTrue(pagina.errorVisible(), "Debe mostrar el error: " + caso);
        assertEquals(antes, contarContactos(), "No debe guardar nada: " + caso);
    }

    // Se ejecuta aunque la prueba falle: deja la base como estaba
    @AfterEach
    void limpiarDatos() {
        if (correoCreado != null) {
            jdbc.update("DELETE FROM contactos WHERE correo = ?", correoCreado);
            correoCreado = null;
        }
    }

    private int contarContactos() {
        return jdbc.queryForObject("SELECT COUNT(*) FROM contactos", Integer.class);
    }
}
