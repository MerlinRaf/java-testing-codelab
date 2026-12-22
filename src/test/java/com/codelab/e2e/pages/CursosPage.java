package com.codelab.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class CursosPage extends BasePage {
    private final By q = By.id("q");
    private final By nivel = By.id("nivel");
    private final By filtrar = By.id("btn-filtrar");
    private final By results = By.id("results-count");
    private final By cards = By.cssSelector(".course-card");

    public CursosPage(WebDriver driver, WebDriverWait wait, String baseUrl) { super(driver, wait, baseUrl); }

    public CursosPage open() { driver.get(baseUrl + "/cursos"); return this; }

    public CursosPage buscar(String texto) {
        WebElement input = visible(q);
        input.clear();
        input.sendKeys(texto);
        clickable(filtrar).click();
        wait.until(ExpectedConditions.urlContains("q="));
        return this;
    }

    public CursosPage filtrarNivel(String valor) {
        WebElement select = visible(nivel);
        select.findElement(By.cssSelector("option[value='" + valor + "']")).click();
        clickable(filtrar).click();
        wait.until(ExpectedConditions.urlContains("nivel=" + valor));
        return this;
    }

    public String resultsText() { return visible(results).getText(); }
    public int cardsCount() { return driver.findElements(cards).size(); }
    public List<String> cardTitles() {
        return driver.findElements(By.cssSelector(".course-card .card-title")).stream().map(WebElement::getText).toList();
    }
    public boolean hasBadge(String text) {
        return driver.findElements(By.cssSelector(".course-card .badge")).stream().anyMatch(b -> b.getText().equalsIgnoreCase(text));
    }
}
