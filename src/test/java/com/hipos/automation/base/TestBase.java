package com.hipos.automation.base;

import com.hipos.automation.config.ConfigManager;
import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.driver.WinAppDriverService;
import io.appium.java_client.windows.WindowsDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase base para todos los tests que usan Page Object Model.
 * 
 * <p>Esta clase proporciona setup y teardown comunes para los tests,
 * incluyendo inicialización del driver, manejo de screenshots en fallos,
 * y limpieza de recursos.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * public class LoginTest extends TestBase {
 *     &#64;Test
 *     public void testLogin() {
 *         LoginPage loginPage = new LoginPage();
 *         loginPage.login("usuario", "password");
 *     }
 * }
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public abstract class TestBase {

    protected static final Logger logger = LogManager.getLogger(TestBase.class);
    protected WindowsDriver driver;
    protected DriverManager driverManager;
    protected WinAppDriverService winAppDriverService;
    protected boolean startWinAppDriver = false; // Configurar según necesidad

    /**
     * Setup antes de cada test.
     * Inicializa el driver y configura el entorno de testing.
     */
    @BeforeEach
    public void setUp() {
        logger.info("=== Iniciando test: {} ===", getClass().getSimpleName());
        
        // Iniciar WinAppDriver si es necesario
        if (startWinAppDriver) {
            winAppDriverService = new WinAppDriverService();
            if (!winAppDriverService.isAvailable()) {
                winAppDriverService.start();
            }
        }
        
        // Inicializar el driver
        driverManager = DriverManager.getInstance();
        driverManager.initializeDriver();
        driver = driverManager.getDriver();
        
        logger.info("Driver inicializado correctamente");
    }

    /**
     * Teardown después de cada test.
     * Cierra el driver y limpia recursos.
     */
    @AfterEach
    public void tearDown() {
        try {
            // Tomar screenshot si el test falló
            if (hasTestFailed()) {
                takeScreenshot("FAILED_" + getClass().getSimpleName());
            }
        } catch (Exception e) {
            logger.warn("Error al tomar screenshot", e);
        } finally {
            // Cerrar el driver
            if (driverManager != null) {
                driverManager.quitDriverSafely();
            }
            
            // Detener WinAppDriver si fue iniciado
            if (winAppDriverService != null && startWinAppDriver) {
                winAppDriverService.stop();
            }
            
            logger.info("=== Test finalizado: {} ===", getClass().getSimpleName());
        }
    }

    /**
     * Verifica si el test actual ha fallado.
     * Este método debe ser sobrescrito por frameworks de testing específicos
     * o implementado usando reflection para detectar el estado del test.
     * 
     * @return true si el test falló, false en caso contrario
     */
    protected boolean hasTestFailed() {
        // Implementación básica - puede ser mejorada con reflection
        // o usando listeners de JUnit
        return false;
    }

    /**
     * Toma un screenshot y lo guarda en el directorio configurado.
     * 
     * @param screenshotName el nombre del screenshot
     * @return la ruta del archivo de screenshot
     */
    protected String takeScreenshot(String screenshotName) {
        try {
            ConfigManager config = ConfigManager.getInstance();
            String screenshotPath = config.getProperty("screenshot.path", "screenshots");
            
            // Crear directorio si no existe
            Path dir = Paths.get(screenshotPath);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
            
            // Generar nombre de archivo con timestamp
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                config.getProperty("date.format", "yyyy-MM-dd_HH-mm-ss"));
            String timestamp = LocalDateTime.now().format(formatter);
            String fileName = String.format("%s_%s.png", screenshotName, timestamp);
            
            Path filePath = dir.resolve(fileName);
            
            // Tomar screenshot
            if (driver != null) {
                TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
                byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
                Files.write(filePath, screenshot);
                logger.info("Screenshot guardado en: {}", filePath.toAbsolutePath());
                return filePath.toAbsolutePath().toString();
            }
        } catch (IOException e) {
            logger.error("Error al guardar screenshot", e);
        }
        return null;
    }

    /**
     * Obtiene el driver actual.
     * 
     * @return el WindowsDriver actual
     */
    protected WindowsDriver getDriver() {
        return driver;
    }
}
