package com.hipos.automation.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/**
 * Configurador de Appium para crear y configurar las capabilities necesarias
 * para la automatización de aplicaciones Windows.
 * 
 * <p>Esta clase encapsula la lógica de configuración de Appium, incluyendo
 * la creación de DesiredCapabilities y la configuración de timeouts.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * DesiredCapabilities capabilities = AppiumConfig.getDefaultCapabilities();
 * WindowsDriver driver = new WindowsDriver(new URL("http://127.0.0.1:4723"), capabilities);
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class AppiumConfig {

    private static final Logger logger = LogManager.getLogger(AppiumConfig.class);
    private static final ConfigManager configManager = ConfigManager.getInstance();

    /**
     * Obtiene las capabilities por defecto para Windows.
     * 
     * @return DesiredCapabilities configuradas para Windows
     */
    public static DesiredCapabilities getDefaultCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        
        // Capabilities básicas
        capabilities.setCapability("platformName", 
            configManager.getAppiumProperty("appium.platform.name", "Windows"));
        capabilities.setCapability("deviceName", 
            configManager.getAppiumProperty("appium.device.name", "WindowsPC"));
        
        // Timeouts
        int newCommandTimeout = configManager.getIntProperty("appium.new.command.timeout", 300);
        capabilities.setCapability("newCommandTimeout", newCommandTimeout);
        
        // App o AppTopLevelWindow (requerido por WinAppDriver)
        // Priorizar 'app' sobre 'appTopLevelWindow' si ambos están configurados
        String app = configManager.getAppiumProperty("appium.app");
        String appTopLevelWindow = configManager.getAppiumProperty("appium.app.top.level.window");
        
        if (app != null && !app.trim().isEmpty()) {
            capabilities.setCapability("app", app.trim());
            logger.info("Capability 'app' configurada desde propiedades: {}", app);
        } else if (appTopLevelWindow != null && !appTopLevelWindow.trim().isEmpty()) {
            capabilities.setCapability("appTopLevelWindow", appTopLevelWindow.trim());
            logger.info("Capability 'appTopLevelWindow' configurada desde propiedades: {}", appTopLevelWindow);
        }
        
        // Capabilities adicionales desde configuración
        String additionalCaps = configManager.getAppiumProperty("appium.additional.capabilities");
        if (additionalCaps != null && !additionalCaps.trim().isEmpty()) {
            parseAdditionalCapabilities(capabilities, additionalCaps);
        }
        
        logger.debug("Capabilities creadas: {}", capabilities);
        return capabilities;
    }

    /**
     * Crea capabilities personalizadas para una aplicación específica.
     * 
     * @param appId el ID de la aplicación (por ejemplo: "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App")
     * @return DesiredCapabilities configuradas para la aplicación específica
     */
    public static DesiredCapabilities getCapabilitiesForApp(String appId) {
        DesiredCapabilities capabilities = getDefaultCapabilities();
        capabilities.setCapability("app", appId);
        logger.info("Capabilities creadas para aplicación: {}", appId);
        return capabilities;
    }

    /**
     * Crea capabilities para una aplicación de escritorio usando la ruta del ejecutable.
     * 
     * @param appPath la ruta completa al ejecutable de la aplicación
     * @return DesiredCapabilities configuradas para la aplicación de escritorio
     */
    public static DesiredCapabilities getCapabilitiesForDesktopApp(String appPath) {
        DesiredCapabilities capabilities = getDefaultCapabilities();
        capabilities.setCapability("app", appPath);
        logger.info("Capabilities creadas para aplicación de escritorio: {}", appPath);
        return capabilities;
    }

    /**
     * Crea capabilities para una aplicación desktop existente usando el handle de la ventana.
     * 
     * <p>Este método es útil para automatizar aplicaciones que ya están ejecutándose,
     * sin necesidad de iniciarlas. El handle de la ventana puede obtenerse usando
     * herramientas como Inspect.exe o UI Automation.</p>
     * 
     * @param windowHandle el handle de la ventana en formato hexadecimal (ej: "0x12345")
     * @return DesiredCapabilities configuradas para la ventana existente
     */
    public static DesiredCapabilities getCapabilitiesForTopLevelWindow(String windowHandle) {
        DesiredCapabilities capabilities = getDefaultCapabilities();
        // Remover 'app' si está configurado, ya que appTopLevelWindow tiene prioridad
        capabilities.setCapability("appTopLevelWindow", windowHandle);
        logger.info("Capabilities creadas para ventana existente con handle: {}", windowHandle);
        return capabilities;
    }

    /**
     * Obtiene la URL del servidor Appium desde la configuración.
     * 
     * @return URL del servidor Appium
     * @throws MalformedURLException si la URL en la configuración es inválida
     */
    public static URL getAppiumServerUrl() throws MalformedURLException {
        String urlString = configManager.getAppiumProperty("appium.server.url", "http://127.0.0.1:4723");
        return new URL(urlString);
    }

    /**
     * Obtiene el timeout de espera implícita en milisegundos.
     * 
     * @return timeout en milisegundos
     */
    public static long getImplicitWaitTimeout() {
        return configManager.getLongProperty("appium.implicit.wait", 5000);
    }

    /**
     * Obtiene el timeout de espera explícita en segundos.
     * 
     * @return timeout en segundos
     */
    public static int getExplicitWaitTimeout() {
        return configManager.getIntProperty("appium.explicit.wait", 30);
    }

    /**
     * Obtiene el timeout de carga de página en segundos.
     * 
     * @return timeout en segundos
     */
    public static int getPageLoadTimeout() {
        return configManager.getIntProperty("appium.page.load.timeout", 30);
    }

    /**
     * Obtiene el timeout de script en segundos.
     * 
     * @return timeout en segundos
     */
    public static int getScriptTimeout() {
        return configManager.getIntProperty("appium.script.timeout", 30);
    }

    /**
     * Parsea capabilities adicionales desde una cadena con formato "key=value,key2=value2".
     * 
     * @param capabilities el objeto DesiredCapabilities donde añadir las capabilities
     * @param additionalCaps la cadena con las capabilities adicionales
     */
    private static void parseAdditionalCapabilities(DesiredCapabilities capabilities, String additionalCaps) {
        String[] pairs = additionalCaps.split(",");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=", 2);
            if (keyValue.length == 2) {
                String key = keyValue[0].trim();
                String value = keyValue[1].trim();
                capabilities.setCapability(key, value);
                logger.debug("Capability adicional añadida: {} = {}", key, value);
            }
        }
    }

    /**
     * Crea un mapa de capabilities personalizadas.
     * Útil para casos donde se necesitan capabilities específicas no cubiertas por los métodos estándar.
     * 
     * @param customCapabilities mapa con las capabilities personalizadas
     * @return DesiredCapabilities con las capabilities por defecto más las personalizadas
     */
    public static DesiredCapabilities getCustomCapabilities(Map<String, Object> customCapabilities) {
        DesiredCapabilities capabilities = getDefaultCapabilities();
        for (Map.Entry<String, Object> entry : customCapabilities.entrySet()) {
            capabilities.setCapability(entry.getKey(), entry.getValue());
        }
        logger.info("Capabilities personalizadas añadidas: {}", customCapabilities.keySet());
        return capabilities;
    }
}
