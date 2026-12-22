package com.codelab.e2e;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UiEnhancementsE2ETest extends BaseE2ETest {

    @Test
    @DisplayName("Portada: tira de calidad, metadatos sociales y JSON-LD")
    void portadaTiraCalidadYMetadatos() {
        driver.get(baseUrl + "/");
        WebElement strip = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quality-strip")));
        assertTrue(strip.findElements(By.cssSelector(".quality-item")).size() >= 5);
        assertEquals("CodeLab", driver.findElement(By.cssSelector("meta[property='og:site_name']")).getAttribute("content"));
        String html = driver.getPageSource();
        assertTrue(html.contains("application/ld+json"));
        assertTrue(html.contains("WebPage"));
    }

    @Test
    @DisplayName("Menú móvil bloquea el scroll y contacto publica FAQPage")
    void menuMovilScrollLockYFaq() {
        driver.manage().window().setSize(new Dimension(390, 844));
        driver.get(baseUrl + "/");
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu-toggle")));
        toggle.click();
        assertTrue(((JavascriptExecutor) driver).executeScript("return document.body.classList.contains('menu-open')").equals(true));
        assertEquals("hidden", ((JavascriptExecutor) driver)
                .executeScript("return window.getComputedStyle(document.body).overflow").toString());
        toggle.sendKeys(Keys.ESCAPE);
        wait.until(d -> !((Boolean) ((JavascriptExecutor) d)
                .executeScript("return document.body.classList.contains('menu-open')")));

        driver.get(baseUrl + "/contacto");
        List<WebElement> faq = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#faq .faq-item")));
        assertTrue(faq.size() >= 3);
        assertTrue(driver.getPageSource().contains("\"@type\": \"FAQPage\""));
    }
}
