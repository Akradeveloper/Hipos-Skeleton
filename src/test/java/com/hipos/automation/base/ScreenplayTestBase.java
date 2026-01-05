package com.hipos.automation.base;

import com.hipos.automation.config.ConfigManager;
import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.driver.WinAppDriverService;
import com.hipos.automation.screenplay.abilities.BrowseTheApplication;
import com.hipos.automation.screenplay.actors.ActorFactory;
import io.appium.java_client.windows.WindowsDriver;
import net.serenitybdd.screenplay.Actor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase base para todos los tests que usan Screenplay Pattern.
 * 
 * <p>Esta clase proporciona setup y teardown comunes para los tests con Screenplay,
 * incluyendo inicialización del driver, creación de actores, manejo de screenshots
 * en fallos, y limpieza de recursos.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * public class LoginScreenplayTest extends ScreenplayTestBase {
 *     private Actor usuario;
 *     
 *     &#64;BeforeEach
 *     public void setUpActor() {
 *         usuario = createActor("Usuario");
 *     }
 *     
 *     &#64;Test
 *     public void testLogin() {
 *         usuario.attemptsTo(
 *             Type.theValue("usuario").into(USERNAME_FIELD),
 *             Click.on(LOGIN_BUTTON)
 *         );
 *     }
 * }
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public abstract class ScreenplayTestBase {

    protected static final Logger logger = LogManager.getLogger(ScreenplayTestBase.class);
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
        logger.info("=== Iniciando test Screenplay: {} ===", getClass().getSimpleName());
        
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
        
        logger.info("Driver inicializado correctamente para Screenplay");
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
            
            logger.info("=== Test Screenplay finalizado: {} ===", getClass().getSimpleName());
        }
    }

    /**
     * Crea un actor con la habilidad BrowseTheApplication.
     * 
     * @param actorName el nombre del actor
     * @return un Actor configurado
     */
    protected Actor createActor(String actorName) {
        return ActorFactory.createActor(actorName, driver);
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
