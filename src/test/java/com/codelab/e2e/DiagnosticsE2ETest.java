package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class DiagnosticsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Manejo controlado de NoSuchElementException con evidencia")
    void noSuchElementControlado() {
        driver.get(baseUrl + "/cursos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("catalogo-titulo")));
        NoSuchElementException ex = assertThrows(NoSuchElementException.class, () ->
                driver.findElement(By.id("selector-que-no-existe"))
        );
        String msg = ex.getMessage() == null ? "" : ex.getMessage().toLowerCase();
        assertTrue(msg.contains("no such element") || msg.contains("unable to locate") || msg.contains("could not be found"),
                "Mensaje inesperado: " + ex.getMessage());
        // guardar evidencia del estado real de la pÃƒÂ¡gina
        assertNotNull(saveEvidence("diagnostico-no-such-element"));
    }

    @Test
    @DisplayName("Formulario contacto invÃƒÂ¡lido: muestra errores y conserva datos")
    void contactoInvalidoGeneraDiagnostico() {
        driver.get(baseUrl + "/contacto");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))).sendKeys("Ana");
        driver.findElement(By.id("correo")).sendKeys("correo-malo");
        driver.findElement(By.id("mensaje")).sendKeys("corto");
        driver.findElement(By.id("btn-enviar-contacto")).click();

        WebElement summary = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("contact-error-summary")));
        assertTrue(summary.isDisplayed());
        // hay mensajes de error de campo
        int errors = driver.findElements(By.cssSelector(".field-error")).size();
        assertTrue(errors >= 1);
        assertEquals("Ana", driver.findElement(By.id("nombre")).getAttribute("value"));
        assertNotNull(saveEvidence("diagnostico-contacto-invalido"));
    }

    @Test
    @DisplayName("404 amigable: muestra mensaje y permite volver al inicio")
    void pagina404Amigable() {
        driver.get(baseUrl + "/pagina-que-no-existe");
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        assertTrue(titulo.getText().contains("No encontramos esta"));
        WebElement volver = driver.findElement(By.linkText("Ir al inicio"));
        volver.click();
        wait.until(ExpectedConditions.urlContains("/"));
        assertTrue(driver.getTitle().contains("CodeLab"));
    }
}


