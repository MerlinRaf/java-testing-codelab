package com.codelab.e2e;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.io.File;
import java.time.Duration;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class BaseE2ETest {

    @LocalServerPort
    protected int port;

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    @BeforeEach
    void setUpBase() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        switch (browser) {
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                if (headless) options.addArguments("--headless=new");
                options.addArguments("--window-size=1366,900");
                String edgeDriverPath = System.getProperty("edgeDriverPath", "C:\\drivers\\msedgedriver.exe");
                File driverFile = new File(edgeDriverPath);
                if (driverFile.exists()) {
                    EdgeDriverService service = new EdgeDriverService.Builder()
                            .usingDriverExecutable(driverFile)
                            .build();
                    driver = new EdgeDriver(service, options);
                } else {
                    driver = new EdgeDriver(options);
                }
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                options.addArguments("--width=1366");
                options.addArguments("--height=900");
                String ffBinary = System.getProperty("firefoxBinary");
                if (ffBinary != null && !ffBinary.isBlank()) {
                    options.setBinary(ffBinary);
                }
                driver = new FirefoxDriver(options);
            }
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                if (headless) options.addArguments("--headless=new");
                options.addArguments("--window-size=1366,900");
                driver = new ChromeDriver(options);
            }
            default -> throw new IllegalArgumentException("Navegador no soportado: " + browser + ". Usa chrome, edge o firefox");
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = "http://localhost:" + port;
    }

    @AfterEach
    void tearDownBase() {
        if (driver != null) {
            driver.quit();
        }
    }
}
