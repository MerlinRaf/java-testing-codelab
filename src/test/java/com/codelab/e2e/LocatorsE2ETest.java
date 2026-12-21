package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

class LocatorsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Localiza elementos del catálogo por id, name y css")
    void localizaPorIdNameCss() {
        driver.get(baseUrl + "/cursos");
        WebElement inputById = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("q"))); // id
        WebElement inputByName = driver.findElement(By.name("q")); // name
        WebElement inputByCss = driver.findElement(By.cssSelector("input#q[type='search']")); // css
        assertEquals(inputById, inputByName);
        assertEquals("Buscar", driver.findElement(By.cssSelector("label[for='q']")).getText());
        assertTrue(inputByCss.isDisplayed());
        assertTrue(driver.findElement(By.id("btn-filtrar")).isEnabled());
    }

    @Test
    @DisplayName("Localiza filtro por id/css y verifica resultados con XPath")
    void localizaFiltroYNavega() {
        driver.get(baseUrl + "/cursos");
        WebElement selectNivel = driver.findElement(By.id("nivel"));
        selectNivel.findElement(By.cssSelector("option[value='Inicial']")).click(); // css
        driver.findElement(By.xpath("//button[@id='btn-filtrar']")).click(); // xpath
        wait.until(ExpectedConditions.urlContains("nivel=Inicial"));
        WebElement count = driver.findElement(By.id("results-count"));
        assertTrue(count.getText().contains("curso(s) encontrado"));
        // linkText para limpiar filtro
        WebElement limpiar = driver.findElement(By.linkText("Quitar filtro"));
        assertTrue(limpiar.isDisplayed());
    }

    @Test
    @DisplayName("Localiza enlaces por linkText y partialLinkText")
    void localizaPorLinkText() {
        driver.get(baseUrl + "/");
        WebElement verTodos = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Ver todos"))); // linkText
        verTodos.click();
        wait.until(ExpectedConditions.urlContains("/cursos"));
        assertTrue(driver.findElement(By.id("catalogo-titulo")).getText().contains("Cursos"));
        // partialLinkText
        driver.get(baseUrl + "/");
        WebElement contacto = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Contact")));
        contacto.click();
        wait.until(ExpectedConditions.urlContains("/contacto"));
        assertTrue(driver.getCurrentUrl().contains("/contacto"));
    }
}
