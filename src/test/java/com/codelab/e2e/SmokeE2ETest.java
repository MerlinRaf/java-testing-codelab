package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class SmokeE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Portada carga y muestra el título CodeLab")
    void homeCarga() {
        driver.get(baseUrl + "/");
        WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        assertTrue(driver.getTitle().contains("CodeLab"));
        assertTrue(h1.getText().toLowerCase().contains("programar"));
    }

    @Test
    @DisplayName("Catálogo muestra cursos y permite filtrar por texto")
    void catalogoFiltra() {
        driver.get(baseUrl + "/cursos");
        WebElement q = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("q")));
        q.clear();
        q.sendKeys("Java");
        driver.findElement(By.cssSelector("form.filters button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("q=Java"));
        String body = driver.findElement(By.tagName("body")).getText();
        assertTrue(body.toLowerCase().contains("java"));
    }

    @Test
    @DisplayName("Contacto envía formulario válido y muestra confirmación")
    void contactoEnvia() {
        driver.get(baseUrl + "/contacto");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))).sendKeys("Ana");
        driver.findElement(By.id("correo")).sendKeys("ana@correo.com");
        driver.findElement(By.id("mensaje")).sendKeys("Hola quiero informacion del curso");
        driver.findElement(By.cssSelector("#form-contacto button[type='submit']")).click();
        WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("contact-success")));
        assertTrue(success.getText().contains("Gracias"));
    }
}
