package com.hipos.automation.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Gestor de configuración para cargar y acceder a propiedades de la aplicación.
 * 
 * <p>Esta clase proporciona un punto centralizado para acceder a todas las
 * configuraciones del proyecto, cargando propiedades desde archivos .properties.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * String timeout = ConfigManager.getInstance().getProperty("default.timeout");
 * int timeoutValue = ConfigManager.getInstance().getIntProperty("default.timeout", 30);
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class ConfigManager {

    private static final Logger logger = LogManager.getLogger(ConfigManager.class);
    private static ConfigManager instance;
    private Properties applicationProperties;
    private Properties appiumProperties;

    /**
     * Constructor privado para implementar patrón Singleton.
     */
    private ConfigManager() {
        loadProperties();
    }

    /**
     * Obtiene la instancia única de ConfigManager (Singleton).
     * 
     * @return la instancia de ConfigManager
     */
    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    /**
     * Carga las propiedades desde los archivos de configuración.
     */
    private void loadProperties() {
        applicationProperties = new Properties();
        appiumProperties = new Properties();

        // Cargar application.properties
        loadPropertiesFile("config/application.properties", applicationProperties);
        
        // Cargar appium.properties
        loadPropertiesFile("config/appium.properties", appiumProperties);
    }

    /**
     * Carga un archivo de propiedades desde el classpath.
     * 
     * @param fileName el nombre del archivo de propiedades
     * @param properties el objeto Properties donde cargar las propiedades
     */
    private void loadPropertiesFile(String fileName, Properties properties) {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                logger.warn("No se pudo encontrar el archivo de propiedades: {}", fileName);
                return;
            }
            properties.load(inputStream);
            logger.info("Propiedades cargadas desde: {}", fileName);
        } catch (IOException e) {
            logger.error("Error al cargar el archivo de propiedades: {}", fileName, e);
        }
    }

    /**
     * Obtiene una propiedad de la configuración de la aplicación.
     * 
     * @param key la clave de la propiedad
     * @return el valor de la propiedad o null si no existe
     */
    public String getProperty(String key) {
        // Primero buscar en application.properties, luego en appium.properties
        String value = applicationProperties.getProperty(key);
        if (value == null) {
            value = appiumProperties.getProperty(key);
        }
        return value;
    }

    /**
     * Obtiene una propiedad de la configuración de la aplicación con un valor por defecto.
     * 
     * @param key la clave de la propiedad
     * @param defaultValue el valor por defecto si la propiedad no existe
     * @return el valor de la propiedad o el valor por defecto
     */
    public String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }

    /**
     * Obtiene una propiedad de la configuración de Appium.
     * 
     * @param key la clave de la propiedad
     * @return el valor de la propiedad o null si no existe
     */
    public String getAppiumProperty(String key) {
        return appiumProperties.getProperty(key);
    }

    /**
     * Obtiene una propiedad de la configuración de Appium con un valor por defecto.
     * 
     * @param key la clave de la propiedad
     * @param defaultValue el valor por defecto si la propiedad no existe
     * @return el valor de la propiedad o el valor por defecto
     */
    public String getAppiumProperty(String key, String defaultValue) {
        return appiumProperties.getProperty(key, defaultValue);
    }

    /**
     * Obtiene una propiedad como entero.
     * 
     * @param key la clave de la propiedad
     * @param defaultValue el valor por defecto si la propiedad no existe o no es un entero válido
     * @return el valor de la propiedad como entero
     */
    public int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.warn("No se pudo convertir la propiedad '{}' a entero. Valor: {}. Usando valor por defecto: {}", 
                       key, value, defaultValue);
            return defaultValue;
        }
    }

    /**
     * Obtiene una propiedad como long.
     * 
     * @param key la clave de la propiedad
     * @param defaultValue el valor por defecto si la propiedad no existe o no es un long válido
     * @return el valor de la propiedad como long
     */
    public long getLongProperty(String key, long defaultValue) {
        String value = getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            logger.warn("No se pudo convertir la propiedad '{}' a long. Valor: {}. Usando valor por defecto: {}", 
                       key, value, defaultValue);
            return defaultValue;
        }
    }

    /**
     * Obtiene una propiedad como booleano.
     * 
     * @param key la clave de la propiedad
     * @param defaultValue el valor por defecto si la propiedad no existe
     * @return el valor de la propiedad como booleano
     */
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }

    /**
     * Recarga las propiedades desde los archivos de configuración.
     * Útil cuando se modifican las propiedades en tiempo de ejecución.
     */
    public void reloadProperties() {
        loadProperties();
        logger.info("Propiedades recargadas");
    }
}
