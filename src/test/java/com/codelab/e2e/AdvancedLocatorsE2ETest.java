package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdvancedLocatorsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("XPath relativo y por texto localiza tarjetas y encabezados")
    void xpathRelativoYTexto() {
        driver.get(baseUrl + "/cursos");
        // XPath relativo por texto visible
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[normalize-space()='Cursos para avanzar paso a paso']")));
        assertTrue(titulo.isDisplayed());

        // XPath que localiza cards por estructura (h2 dentro de article)
        List<WebElement> cards = driver.findElements(By.xpath("//article[contains(@class,'course-card')]//h2"));
        assertTrue(cards.size() >= 1);
        assertFalse(cards.get(0).getText().isBlank());
    }

    @Test
    @DisplayName("CSS avanzado y colección de elementos en el catálogo")
    void cssAvanzadoYColeccion() {
        driver.get(baseUrl + "/cursos?q=Java");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("results-count")));
        // CSS con atributo
        WebElement input = driver.findElement(By.cssSelector("input[name='q'][type='search']"));
        assertEquals("Java", input.getAttribute("value"));

        // colección: todos los badges de nivel
        List<WebElement> badges = driver.findElements(By.cssSelector(".course-card .badge"));
        assertFalse(badges.isEmpty());
        for (WebElement b : badges) {
            assertFalse(b.getText().isBlank());
        }

        // nth-of-type / estructura CSS
        WebElement firstCard = driver.findElement(By.cssSelector(".cards-grid .course-card:first-of-type h2"));
        assertTrue(firstCard.isDisplayed());
    }

    @Test
    @DisplayName("XPath axes: ancestor/label-for y navegación por estructura")
    void xpathAxesYNavegacion() {
        driver.get(baseUrl + "/contacto");
        // localizar input por su label (eje following / relación for)
        WebElement labelNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[@for='nombre' and normalize-space()='Nombre']")));
        WebElement inputNombre = driver.findElement(By.xpath("//label[@for='nombre']/following-sibling::input[@id='nombre']"));
        assertTrue(labelNombre.isDisplayed());
        assertEquals("nombre", inputNombre.getAttribute("id"));

        // ancestor: desde el input subir al form
        WebElement form = inputNombre.findElement(By.xpath("./ancestor::form[@id='form-contacto']"));
        assertNotNull(form);

        // verificar enlace activo de navegación usando css + atributo aria-current
        driver.get(baseUrl + "/cursos");
        WebElement active = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("nav a[aria-current='page']")));
        assertEquals("Cursos", active.getText().trim());
    }
}
