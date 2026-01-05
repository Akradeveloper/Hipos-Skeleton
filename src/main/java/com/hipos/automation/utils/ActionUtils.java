package com.hipos.automation.utils;

import com.hipos.automation.exceptions.AutomationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Utilidades para realizar acciones comunes en elementos de la interfaz.
 * 
 * <p>Esta clase proporciona métodos helper para acciones comunes como
 * click, escribir texto, scroll, etc., con manejo de errores y logging.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * ActionUtils.click(driver, element);
 * ActionUtils.typeText(driver, element, "texto");
 * ActionUtils.doubleClick(driver, element);
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class ActionUtils {

    private static final Logger logger = LogManager.getLogger(ActionUtils.class);

    /**
     * Realiza un click en un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que hacer click
     * @throws AutomationException si no se puede hacer click en el elemento
     */
    public static void click(WebDriver driver, WebElement element) {
        try {
            logger.debug("Haciendo click en elemento...");
            WaitUtils.waitForElementToBeClickable(driver, element);
            element.click();
            logger.debug("Click realizado correctamente");
        } catch (Exception e) {
            logger.error("Error al hacer click en el elemento", e);
            throw new AutomationException("No se pudo hacer click en el elemento", e);
        }
    }

    /**
     * Realiza un doble click en un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que hacer doble click
     * @throws AutomationException si no se puede hacer doble click en el elemento
     */
    public static void doubleClick(WebDriver driver, WebElement element) {
        try {
            logger.debug("Haciendo doble click en elemento...");
            WaitUtils.waitForElementToBeClickable(driver, element);
            Actions actions = new Actions(driver);
            actions.doubleClick(element).perform();
            logger.debug("Doble click realizado correctamente");
        } catch (Exception e) {
            logger.error("Error al hacer doble click en el elemento", e);
            throw new AutomationException("No se pudo hacer doble click en el elemento", e);
        }
    }

    /**
     * Realiza un click derecho (context menu) en un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que hacer click derecho
     * @throws AutomationException si no se puede hacer click derecho en el elemento
     */
    public static void rightClick(WebDriver driver, WebElement element) {
        try {
            logger.debug("Haciendo click derecho en elemento...");
            WaitUtils.waitForElementToBeClickable(driver, element);
            Actions actions = new Actions(driver);
            actions.contextClick(element).perform();
            logger.debug("Click derecho realizado correctamente");
        } catch (Exception e) {
            logger.error("Error al hacer click derecho en el elemento", e);
            throw new AutomationException("No se pudo hacer click derecho en el elemento", e);
        }
    }

    /**
     * Escribe texto en un elemento (campo de texto, textarea, etc.).
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que escribir
     * @param text el texto a escribir
     * @throws AutomationException si no se puede escribir en el elemento
     */
    public static void typeText(WebDriver driver, WebElement element, String text) {
        try {
            logger.debug("Escribiendo texto en elemento: {}", text);
            WaitUtils.waitForElementToBeVisible(driver, element);
            element.clear();
            element.sendKeys(text);
            logger.debug("Texto escrito correctamente");
        } catch (Exception e) {
            logger.error("Error al escribir texto en el elemento", e);
            throw new AutomationException("No se pudo escribir texto en el elemento", e);
        }
    }

    /**
     * Limpia el texto de un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento a limpiar
     * @throws AutomationException si no se puede limpiar el elemento
     */
    public static void clearText(WebDriver driver, WebElement element) {
        try {
            logger.debug("Limpiando texto del elemento...");
            WaitUtils.waitForElementToBeVisible(driver, element);
            element.clear();
            logger.debug("Texto limpiado correctamente");
        } catch (Exception e) {
            logger.error("Error al limpiar el texto del elemento", e);
            throw new AutomationException("No se pudo limpiar el texto del elemento", e);
        }
    }

    /**
     * Obtiene el texto de un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento del que obtener el texto
     * @return el texto del elemento
     * @throws AutomationException si no se puede obtener el texto
     */
    public static String getText(WebDriver driver, WebElement element) {
        try {
            logger.debug("Obteniendo texto del elemento...");
            WaitUtils.waitForElementToBeVisible(driver, element);
            String text = element.getText();
            logger.debug("Texto obtenido: {}", text);
            return text;
        } catch (Exception e) {
            logger.error("Error al obtener el texto del elemento", e);
            throw new AutomationException("No se pudo obtener el texto del elemento", e);
        }
    }

    /**
     * Presiona una tecla en un elemento.
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que presionar la tecla
     * @param key la tecla a presionar (Keys.ENTER, Keys.TAB, etc.)
     * @throws AutomationException si no se puede presionar la tecla
     */
    public static void pressKey(WebDriver driver, WebElement element, Keys key) {
        try {
            logger.debug("Presionando tecla {} en elemento...", key);
            WaitUtils.waitForElementToBeVisible(driver, element);
            element.sendKeys(key);
            logger.debug("Tecla presionada correctamente");
        } catch (Exception e) {
            logger.error("Error al presionar la tecla en el elemento", e);
            throw new AutomationException("No se pudo presionar la tecla en el elemento", e);
        }
    }

    /**
     * Presiona una combinación de teclas (por ejemplo, Ctrl+C).
     * 
     * @param driver el WebDriver
     * @param element el elemento en el que presionar las teclas
     * @param key1 la primera tecla (por ejemplo, Keys.CONTROL)
     * @param key2 la segunda tecla (por ejemplo, "c")
     * @throws AutomationException si no se puede presionar la combinación de teclas
     */
    public static void pressKeyCombination(WebDriver driver, WebElement element, Keys key1, String key2) {
        try {
            logger.debug("Presionando combinación de teclas {} + {} en elemento...", key1, key2);
            WaitUtils.waitForElementToBeVisible(driver, element);
            Actions actions = new Actions(driver);
            actions.keyDown(key1).sendKeys(key2).keyUp(key1).perform();
            logger.debug("Combinación de teclas presionada correctamente");
        } catch (Exception e) {
            logger.error("Error al presionar la combinación de teclas en el elemento", e);
            throw new AutomationException("No se pudo presionar la combinación de teclas en el elemento", e);
        }
    }

    /**
     * Mueve el mouse sobre un elemento (hover).
     * 
     * @param driver el WebDriver
     * @param element el elemento sobre el que mover el mouse
     * @throws AutomationException si no se puede mover el mouse sobre el elemento
     */
    public static void hover(WebDriver driver, WebElement element) {
        try {
            logger.debug("Moviendo mouse sobre elemento...");
            WaitUtils.waitForElementToBeVisible(driver, element);
            Actions actions = new Actions(driver);
            actions.moveToElement(element).perform();
            logger.debug("Mouse movido correctamente");
        } catch (Exception e) {
            logger.error("Error al mover el mouse sobre el elemento", e);
            throw new AutomationException("No se pudo mover el mouse sobre el elemento", e);
        }
    }

    /**
     * Arrastra y suelta un elemento desde una posición a otra.
     * 
     * @param driver el WebDriver
     * @param source el elemento origen
     * @param target el elemento destino
     * @throws AutomationException si no se puede arrastrar y soltar
     */
    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
        try {
            logger.debug("Arrastrando y soltando elemento...");
            WaitUtils.waitForElementToBeVisible(driver, source);
            WaitUtils.waitForElementToBeVisible(driver, target);
            Actions actions = new Actions(driver);
            actions.dragAndDrop(source, target).perform();
            logger.debug("Arrastre y suelta realizado correctamente");
        } catch (Exception e) {
            logger.error("Error al arrastrar y soltar el elemento", e);
            throw new AutomationException("No se pudo arrastrar y soltar el elemento", e);
        }
    }

    /**
     * Verifica si un elemento está visible.
     * 
     * @param driver el WebDriver
     * @param element el elemento a verificar
     * @return true si el elemento está visible, false en caso contrario
     */
    public static boolean isElementVisible(WebDriver driver, WebElement element) {
        try {
            WaitUtils.waitForElementToBeVisible(driver, element);
            return element.isDisplayed();
        } catch (Exception e) {
            logger.debug("Elemento no visible: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Verifica si un elemento está habilitado.
     * 
     * @param driver el WebDriver
     * @param element el elemento a verificar
     * @return true si el elemento está habilitado, false en caso contrario
     */
    public static boolean isElementEnabled(WebDriver driver, WebElement element) {
        try {
            WaitUtils.waitForElementToBeVisible(driver, element);
            return element.isEnabled();
        } catch (Exception e) {
            logger.debug("Elemento no habilitado: {}", e.getMessage());
            return false;
        }
    }
}
