package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class CourseDetailE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Detalle de curso: muestra info, temario, inscripción simulada y compartir")
    void detalleCursoFlujo() {
        driver.get(baseUrl + "/cursos/java-desde-cero");
        WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("course-title")));
        assertEquals("Java desde cero", h1.getText());
        assertTrue(driver.findElement(By.id("course-instructor")).getText().contains("Ana"));
        assertTrue(driver.findElement(By.id("course-price")).isDisplayed());
        // temario desplegable
        WebElement summary = driver.findElement(By.cssSelector("#course-syllabus details summary"));
        assertTrue(summary.getText().toLowerCase().contains("módulo 1"));
        // inscripción simulada
        driver.findElement(By.id("enroll-name")).sendKeys("Luis");
        driver.findElement(By.id("enroll-email")).sendKeys("luis@correo.com");
        driver.findElement(By.id("btn-inscribirme")).click();
        WebElement res = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("enroll-result")));
        assertTrue(res.getText().toLowerCase().contains("inscripción simulada"));
        // compartir (muestra resultado accesible: copiado o enlace)
        WebElement shareBtn = driver.findElement(By.id("btn-compartir"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", shareBtn);
        wait.until(d -> {
            String t = d.findElement(By.id("share-result")).getText().toLowerCase();
            return t.contains("enlace") || t.contains("copi") || t.contains("compart");
        });
        String share = driver.findElement(By.id("share-result")).getText().toLowerCase();
        assertTrue(share.contains("enlace") || share.contains("copi") || share.contains("compart"));
    }
}
