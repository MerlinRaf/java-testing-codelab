package com.codelab.e2e;

import com.codelab.e2e.pages.ContactoPage;
import com.codelab.e2e.pages.CursosPage;
import com.codelab.e2e.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class AcceptanceE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Aceptación: recorrido completo (inicio, catálogo, contacto, tarea)")
    void recorridoCompleto() {
        // Inicio
        HomePage home = new HomePage(driver, wait, baseUrl).open();
        assertTrue(home.title().contains("CodeLab"));
        assertTrue(home.heading().contains("Aprende a programar"));

        // Catálogo: filtrar
        CursosPage cursos = home.clickVerTodos();
        cursos.buscar("Java");
        assertTrue(cursos.cardsCount() >= 1);
        assertTrue(cursos.resultsText().contains("curso(s) encontrado"));

        // Contacto válido
        ContactoPage contacto = new ContactoPage(driver, wait, baseUrl).open();
        contacto.fill("Ana", "ana@correo.com", "Quiero inscribirme al curso de Java").submit();
        assertTrue(contacto.successText().contains("Gracias"));

        // Tarea (crear y completar)
        HomePage home2 = new HomePage(driver, wait, baseUrl).open();
        home2.crearTarea("Revisar proyecto final");
        assertTrue(home2.tareaVisible("Revisar proyecto final"));
        home2.completarTarea("Revisar proyecto final");
        // verificación final: sigue en la app
        assertTrue(driver.findElement(By.id("titulo-tareas")).isDisplayed());
    }
}
