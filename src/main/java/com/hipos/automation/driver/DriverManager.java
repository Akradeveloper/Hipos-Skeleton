package com.hipos.automation.driver;

import com.hipos.automation.config.AppiumConfig;
import com.hipos.automation.exceptions.AutomationException;
import io.appium.java_client.windows.WindowsDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

/**
 * Gestor de drivers para manejar instancias de WindowsDriver.
 * 
 * <p>Esta clase implementa el patrón Singleton para gestionar una única
 * instancia del driver durante la ejecución de los tests. Proporciona métodos
 * para inicializar, obtener y cerrar el driver.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * // Inicializar el driver
 * DriverManager.getInstance().initializeDriver();
 * 
 * // Obtener el driver
 * WindowsDriver driver = DriverManager.getInstance().getDriver();
 * 
 * // Cerrar el driver
 * DriverManager.getInstance().quitDriver();
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class DriverManager {

    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static DriverManager instance;
    private WindowsDriver driver;
    private boolean isDriverInitialized = false;

    /**
     * Constructor privado para implementar patrón Singleton.
     */
    private DriverManager() {
        // Constructor privado para Singleton
    }

    /**
     * Obtiene la instancia única de DriverManager (Singleton).
     * 
     * @return la instancia de DriverManager
     */
    public static synchronized DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    /**
     * Inicializa el driver con las capabilities por defecto.
     * 
     * @throws AutomationException si hay un error al inicializar el driver
     */
    public void initializeDriver() {
        initializeDriver(AppiumConfig.getDefaultCapabilities());
    }

    /**
     * Inicializa el driver con capabilities personalizadas.
     * 
     * @param capabilities las capabilities a usar para inicializar el driver
     * @throws AutomationException si hay un error al inicializar el driver
     */
    public void initializeDriver(DesiredCapabilities capabilities) {
        if (isDriverInitialized && driver != null) {
            logger.warn("El driver ya está inicializado. Cerrando driver existente...");
            quitDriver();
        }

        try {
            URL serverUrl = AppiumConfig.getAppiumServerUrl();
            logger.info("Inicializando WindowsDriver con URL: {}", serverUrl);
            
            driver = new WindowsDriver(serverUrl, capabilities);
            
            // Configurar timeouts
            // Nota: WinAppDriver solo soporta implicitlyWait para aplicaciones Windows.
            // pageLoadTimeout y setScriptTimeout no están soportados porque son conceptos
            // específicos de navegadores web, no aplicables a aplicaciones desktop.
            long implicitWait = AppiumConfig.getImplicitWaitTimeout();
            driver.manage().timeouts().implicitlyWait(implicitWait, TimeUnit.MILLISECONDS);
            
            isDriverInitialized = true;
            logger.info("WindowsDriver inicializado correctamente");
            
        } catch (MalformedURLException e) {
            logger.error("URL del servidor Appium inválida", e);
            throw new AutomationException("Error al inicializar el driver: URL inválida", e);
        } catch (Exception e) {
            logger.error("Error al inicializar el driver", e);
            throw new AutomationException("Error al inicializar el driver", e);
        }
    }

    /**
     * Inicializa el driver para una aplicación específica.
     * 
     * @param appId el ID de la aplicación (por ejemplo: "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App")
     * @throws AutomationException si hay un error al inicializar el driver
     */
    public void initializeDriverForApp(String appId) {
        DesiredCapabilities capabilities = AppiumConfig.getCapabilitiesForApp(appId);
        initializeDriver(capabilities);
    }

    /**
     * Inicializa el driver para una aplicación de escritorio.
     * 
     * @param appPath la ruta completa al ejecutable de la aplicación
     * @throws AutomationException si hay un error al inicializar el driver
     */
    public void initializeDriverForDesktopApp(String appPath) {
        DesiredCapabilities capabilities = AppiumConfig.getCapabilitiesForDesktopApp(appPath);
        initializeDriver(capabilities);
    }

    /**
     * Obtiene la instancia del driver.
     * 
     * @return la instancia de WindowsDriver
     * @throws AutomationException si el driver no está inicializado
     */
    public WindowsDriver getDriver() {
        if (!isDriverInitialized || driver == null) {
            throw new AutomationException("El driver no está inicializado. Llama a initializeDriver() primero.");
        }
        return driver;
    }

    /**
     * Verifica si el driver está inicializado.
     * 
     * @return true si el driver está inicializado, false en caso contrario
     */
    public boolean isDriverInitialized() {
        return isDriverInitialized && driver != null;
    }

    /**
     * Cierra el driver y limpia la instancia.
     */
    public void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
                logger.info("Driver cerrado correctamente");
            } catch (Exception e) {
                logger.warn("Error al cerrar el driver", e);
            } finally {
                driver = null;
                isDriverInitialized = false;
            }
        }
    }

    /**
     * Cierra el driver de forma segura, capturando cualquier excepción.
     * Útil para usar en bloques finally.
     */
    public void quitDriverSafely() {
        try {
            quitDriver();
        } catch (Exception e) {
            logger.error("Error al cerrar el driver de forma segura", e);
        }
    }

    /**
     * Reinicia el driver cerrando el actual y creando uno nuevo.
     * 
     * @throws AutomationException si hay un error al reiniciar el driver
     */
    public void restartDriver() {
        logger.info("Reiniciando el driver...");
        quitDriver();
        initializeDriver();
    }
}
