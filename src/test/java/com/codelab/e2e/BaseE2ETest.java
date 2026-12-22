package com.codelab.e2e;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class BaseE2ETest {

    @LocalServerPort
    protected int port;

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    @RegisterExtension
    TestWatcher watcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            saveEvidence("FAIL-" + context.getDisplayName());
        }
        @Override
        public void testSuccessful(ExtensionContext context) {
            // evidencia opcional solo cuando se pida explícitamente
            if (Boolean.getBoolean("evidence.always")) {
                saveEvidence("OK-" + context.getDisplayName());
            }
        }
    };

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

    protected Path saveEvidence(String name) {
        if (driver == null) return null;
        try {
            Path dir = Path.of("target", "e2e-evidence");
            Files.createDirectories(dir);
            String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"));
            String safe = name.replaceAll("[^a-zA-Z0-9-_\\.]", "_");
            if (safe.length() > 120) safe = safe.substring(0, 120);
            Path screenshot = dir.resolve(safe + "-" + stamp + ".png");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), screenshot, StandardCopyOption.REPLACE_EXISTING);
            Path html = dir.resolve(safe + "-" + stamp + ".html");
            Files.writeString(html, driver.getPageSource());
            System.out.println("[EVIDENCE] " + screenshot.toAbsolutePath());
            return screenshot;
        } catch (Exception e) {
            System.out.println("[EVIDENCE] No se pudo guardar evidencia: " + e.getMessage());
            return null;
        }
    }

    @AfterEach
    void tearDownBase() {
        if (driver != null) {
            driver.quit();
        }
    }
}
