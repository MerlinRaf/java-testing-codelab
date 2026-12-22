package com.codelab.e2e;

import com.codelab.e2e.pages.ContactoPage;
import com.codelab.e2e.pages.CursosPage;
import com.codelab.e2e.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PomFlowE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("POM: navegar portada -> cursos y filtrar por texto")
    void flujoCatalogo() {
        HomePage home = new HomePage(driver, wait, baseUrl).open();
        assertTrue(home.title().contains("CodeLab"));
        CursosPage cursos = home.clickVerTodos();
        cursos.buscar("Java");
        assertTrue(cursos.resultsText().contains("curso(s) encontrado"));
        assertTrue(cursos.cardsCount() >= 1);
    }

    @Test
    @DisplayName("POM: contacto válido muestra mensaje de éxito")
    void contactoValido() {
        ContactoPage contacto = new ContactoPage(driver, wait, baseUrl).open();
        contacto.fill("Ana", "ana@correo.com", "Hola quiero información del curso").submit();
        assertTrue(contacto.successText().contains("Gracias"));
    }

    @Test
    @DisplayName("POM: contacto inválido muestra error y conserva nombre")
    void contactoInvalido() {
        ContactoPage contacto = new ContactoPage(driver, wait, baseUrl).open();
        contacto.fill("Ana", "correo-malo", "corto").submit();
        assertTrue(contacto.errorVisible());
        assertEquals("Ana", contacto.nombreValue());
    }

    @Test
    @DisplayName("POM: crear, completar y eliminar tarea desde HomePage")
    void flujoTareas() {
        HomePage home = new HomePage(driver, wait, baseUrl).open();
        home.crearTarea("Tarea POM");
        assertTrue(home.tareaVisible("Tarea POM"));
        home.completarTarea("Tarea POM");
        home.eliminarTarea("Tarea POM");
    }
}
