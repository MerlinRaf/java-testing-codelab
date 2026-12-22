package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class WaitsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Espera explícita: la recomendación aparece tras el clic")
    void recomendacionApareceConEspera() {
        driver.get(baseUrl + "/");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-recomendacion")));
        btn.click();
        // espera explícita a que el elemento sea visible (aparece luego de ~1.2s)
        WebElement tip = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recomendacion")));
        assertTrue(tip.isDisplayed());
        assertTrue(tip.getText().contains("Introducción a Java"));
        assertEquals("true", btn.getAttribute("aria-expanded"));
    }

    @Test
    @DisplayName("Espera explícita: el contador se actualiza después de escribir")
    void contadorSeActualiza() {
        driver.get(baseUrl + "/contacto");
        WebElement mensaje = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje")));
        mensaje.sendKeys("Mensaje con espera");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("mensaje-count"), "18 / 500"));
        assertEquals("18 / 500", driver.findElement(By.id("mensaje-count")).getText());
    }

    @Test
    @DisplayName("Espera explícita: tras filtrar catálogo aparece el conteo")
    void catalogoMuestraConteoTrasFiltro() {
        driver.get(baseUrl + "/cursos");
        WebElement q = wait.until(ExpectedConditions.elementToBeClickable(By.id("q")));
        q.clear();
        q.sendKeys("Testing");
        driver.findElement(By.id("btn-filtrar")).click();
        wait.until(ExpectedConditions.urlContains("q=Testing"));
        WebElement count = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("results-count")));
        assertTrue(count.getText().contains("curso(s) encontrado"));
    }
}
