package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class InteractionsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Contacto: muestra contador de caracteres al escribir")
    void contadorMensaje() {
        driver.get(baseUrl + "/contacto");
        WebElement mensaje = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje")));
        WebElement count = driver.findElement(By.id("mensaje-count"));
        assertTrue(count.getText().contains("0 / 500"));
        mensaje.sendKeys("Hola CodeLab");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("mensaje-count"), "12 / 500"));
        assertEquals("12 / 500", driver.findElement(By.id("mensaje-count")).getText());
    }

    @Test
    @DisplayName("Contacto: envío inválido muestra error y mantiene valores escritos")
    void contactoInvalidoMuestraError() {
        driver.get(baseUrl + "/contacto");
        WebElement nombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre")));
        nombre.sendKeys("Ana");
        driver.findElement(By.id("correo")).sendKeys("correo-malo");
        driver.findElement(By.id("mensaje")).sendKeys("corto");
        driver.findElement(By.id("btn-enviar-contacto")).click();
        WebElement summary = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("contact-error-summary")));
        assertTrue(summary.isDisplayed());
        // el nombre se conserva
        assertEquals("Ana", driver.findElement(By.id("nombre")).getAttribute("value"));
    }

    @Test
    @DisplayName("Tareas: crear, completar y eliminar una tarea")
    void tareasCrearCompletarEliminar() {
        driver.get(baseUrl + "/#gestor-tareas");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("titulo-tarea")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", input);
        input.clear();
        input.sendKeys("Aprender Selenium");
        WebElement form = driver.findElement(By.cssSelector("form.task-form"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].requestSubmit ? arguments[0].requestSubmit() : arguments[0].submit();", form);

        // esperar confirmación de creación (mensaje flash) y luego verificar la tarea en la lista
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']")),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success"))
        ));
        // asegurar que la lista muestre la tarea (recargar ancla si el redirect perdió el render)
        if (driver.findElements(By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']")).isEmpty()) {
            driver.get(baseUrl + "/#gestor-tareas");
        }
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']")));
        assertTrue(titulo.isDisplayed());

        // completar (toggle)
        WebElement item = titulo.findElement(By.xpath("./ancestor::li[contains(@class,'task-item')]"));
        WebElement toggle = item.findElement(By.cssSelector("form.task-toggle-form button.task-toggle"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", toggle);
        wait.until(ExpectedConditions.attributeContains(
                By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']"),
                "class", "done"));

        // eliminar
        WebElement item2 = driver.findElement(By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']/ancestor::li[contains(@class,'task-item')]"));
        WebElement del = item2.findElement(By.cssSelector("form[action*='/eliminar'] button.btn-icon"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", del);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//span[contains(@class,'task-title') and normalize-space()='Aprender Selenium']")));
    }
}
