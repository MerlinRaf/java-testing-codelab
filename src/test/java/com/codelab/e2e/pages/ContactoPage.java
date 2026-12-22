package com.codelab.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactoPage extends BasePage {
    private final By nombre = By.id("nombre");
    private final By correo = By.id("correo");
    private final By mensaje = By.id("mensaje");
    private final By enviar = By.id("btn-enviar-contacto");
    private final By success = By.id("contact-success");
    private final By errorSummary = By.id("contact-error-summary");
    private final By counter = By.id("mensaje-count");

    public ContactoPage(WebDriver driver, WebDriverWait wait, String baseUrl) { super(driver, wait, baseUrl); }

    public ContactoPage open() { driver.get(baseUrl + "/contacto"); return this; }

    public ContactoPage fill(String n, String c, String m) {
        visible(nombre).clear(); driver.findElement(nombre).sendKeys(n);
        driver.findElement(correo).clear(); driver.findElement(correo).sendKeys(c);
        driver.findElement(mensaje).clear(); driver.findElement(mensaje).sendKeys(m);
        return this;
    }

    public ContactoPage submit() { clickable(enviar).click(); return this; }
    public String successText() { return visible(success).getText(); }
    public boolean errorVisible() { return visible(errorSummary).isDisplayed(); }
    public String nombreValue() { return driver.findElement(nombre).getAttribute("value"); }
    public String counterText() { return visible(counter).getText(); }
    public ContactoPage typeMensaje(String m) { visible(mensaje).sendKeys(m); return this; }
    public void waitCounter(String text) { wait.until(ExpectedConditions.textToBePresentInElementLocated(counter, text)); }
}
