package com.codelab.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {
    private final By h1 = By.tagName("h1");
    private final By recomendacionBtn = By.id("btn-recomendacion");
    private final By recomendacion = By.id("recomendacion");
    private final By tituloTarea = By.id("titulo-tarea");
    private final By formTarea = By.cssSelector("form.task-form");
    private final By verTodos = By.linkText("Ver todos");

    public HomePage(WebDriver driver, WebDriverWait wait, String baseUrl) { super(driver, wait, baseUrl); }

    public HomePage open() { driver.get(baseUrl + "/"); return this; }
    public String heading() { return visible(h1).getText(); }
    public CursosPage clickVerTodos() { clickable(verTodos).click(); return new CursosPage(driver, wait, baseUrl); }
    public void clickRecomendacion() { clickable(recomendacionBtn).click(); }
    public String recomendacionTexto() { return visible(recomendacion).getText(); }
    public String recomendacionAriaExpanded() { return driver.findElement(recomendacionBtn).getAttribute("aria-expanded"); }

    public HomePage crearTarea(String titulo) {
        driver.get(baseUrl + "/#gestor-tareas");
        var input = visible(tituloTarea);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", input);
        input.clear();
        input.sendKeys(titulo);
        jsSubmit(driver.findElement(formTarea));
        By task = By.xpath("//span[contains(@class,'task-title') and normalize-space()='" + titulo + "']");
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(task),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success"))
        ));
        if (driver.findElements(task).isEmpty()) {
            driver.get(baseUrl + "/#gestor-tareas");
        }
        visible(task);
        return this;
    }

    public HomePage completarTarea(String titulo) {
        By task = By.xpath("//span[contains(@class,'task-title') and normalize-space()='" + titulo + "']");
        var title = visible(task);
        var item = title.findElement(By.xpath("./ancestor::li[contains(@class,'task-item')]"));
        jsClick(item.findElement(By.cssSelector("form.task-toggle-form button.task-toggle")));
        wait.until(d -> {
            String cls = d.findElement(task).getDomAttribute("class");
            if (cls == null) cls = d.findElement(task).getAttribute("class");
            return cls != null && cls.contains("done");
        });
        return this;
    }

    public HomePage eliminarTarea(String titulo) {
        By task = By.xpath("//span[contains(@class,'task-title') and normalize-space()='" + titulo + "']");
        var title = visible(task);
        var item = title.findElement(By.xpath("./ancestor::li[contains(@class,'task-item')]"));
        jsClick(item.findElement(By.cssSelector("form[action*='/eliminar'] button.btn-icon")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(task));
        return this;
    }

    public boolean tareaVisible(String titulo) {
        return !driver.findElements(By.xpath("//span[contains(@class,'task-title') and normalize-space()='" + titulo + "']")).isEmpty();
    }
}

