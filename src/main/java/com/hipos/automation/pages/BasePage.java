package com.hipos.automation.pages;

import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.utils.ActionUtils;
import com.hipos.automation.utils.WaitUtils;
import io.appium.java_client.windows.WindowsDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Clase base para todos los Page Objects en el patrón Page Object Model.
 * 
 * <p>Esta clase proporciona métodos comunes y reutilizables para interactuar
 * con elementos de la interfaz, incluyendo búsqueda de elementos, esperas,
 * clicks, escritura de texto, etc.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * public class LoginPage extends BasePage {
 *     private By usernameField = By.name("username");
 *     private By passwordField = By.name("password");
 *     
 *     public void login(String username, String password) {
 *         typeText(usernameField, username);
 *         typeText(passwordField, password);
 *         click(loginButton);
 *     }
 * }
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public abstract class BasePage {

    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected WindowsDriver driver;

    /**
     * Constructor que inicializa el driver desde DriverManager.
     */
    protected BasePage() {
        this.driver = DriverManager.getInstance().getDriver();
    }

    /**
     * Constructor con driver específico (útil para testing o casos especiales).
     * 
     * @param driver el WindowsDriver a usar
     */
    protected BasePage(WindowsDriver driver) {
        this.driver = driver;
    }

    /**
     * Busca un elemento usando un localizador By.
     * 
     * @param locator el localizador del elemento
     * @return el WebElement encontrado
     */
    protected WebElement findElement(By locator) {
        logger.debug("Buscando elemento con localizador: {}", locator);
        return driver.findElement(locator);
    }

    /**
     * Busca múltiples elementos usando un localizador By.
     * 
     * @param locator el localizador de los elementos
     * @return lista de WebElements encontrados
     */
    protected List<WebElement> findElements(By locator) {
        logger.debug("Buscando elementos con localizador: {}", locator);
        return driver.findElements(locator);
    }

    /**
     * Espera hasta que un elemento sea visible.
     * 
     * @param locator el localizador del elemento
     * @return el elemento visible
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        return WaitUtils.waitForElementToBeVisible(driver, findElement(locator));
    }

    /**
     * Espera hasta que un elemento sea clickeable.
     * 
     * @param locator el localizador del elemento
     * @return el elemento clickeable
     */
    protected WebElement waitForElementToBeClickable(By locator) {
        return WaitUtils.waitForElementToBeClickable(driver, findElement(locator));
    }

    /**
     * Espera hasta que un elemento sea invisible.
     * 
     * @param locator el localizador del elemento
     * @return true si el elemento se vuelve invisible
     */
    protected boolean waitForElementToBeInvisible(By locator) {
        return WaitUtils.waitForCondition(driver, 
            ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Hace click en un elemento.
     * 
     * @param locator el localizador del elemento
     */
    protected void click(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        ActionUtils.click(driver, element);
    }

    /**
     * Hace click en un elemento WebElement directamente.
     * 
     * @param element el elemento en el que hacer click
     */
    protected void click(WebElement element) {
        ActionUtils.click(driver, element);
    }

    /**
     * Escribe texto en un elemento.
     * 
     * @param locator el localizador del elemento
     * @param text el texto a escribir
     */
    protected void typeText(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        ActionUtils.typeText(driver, element, text);
    }

    /**
     * Escribe texto en un elemento WebElement directamente.
     * 
     * @param element el elemento en el que escribir
     * @param text el texto a escribir
     */
    protected void typeText(WebElement element, String text) {
        ActionUtils.typeText(driver, element, text);
    }

    /**
     * Limpia el texto de un elemento.
     * 
     * @param locator el localizador del elemento
     */
    protected void clearText(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        ActionUtils.clearText(driver, element);
    }

    /**
     * Obtiene el texto de un elemento.
     * 
     * @param locator el localizador del elemento
     * @return el texto del elemento
     */
    protected String getText(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        return ActionUtils.getText(driver, element);
    }

    /**
     * Obtiene el texto de un elemento WebElement directamente.
     * 
     * @param element el elemento del que obtener el texto
     * @return el texto del elemento
     */
    protected String getText(WebElement element) {
        return ActionUtils.getText(driver, element);
    }

    /**
     * Presiona una tecla en un elemento.
     * 
     * @param locator el localizador del elemento
     * @param key la tecla a presionar
     */
    protected void pressKey(By locator, Keys key) {
        WebElement element = waitForElementToBeVisible(locator);
        ActionUtils.pressKey(driver, element, key);
    }

    /**
     * Verifica si un elemento está visible.
     * 
     * @param locator el localizador del elemento
     * @return true si el elemento está visible, false en caso contrario
     */
    protected boolean isElementVisible(By locator) {
        try {
            WebElement element = findElement(locator);
            return ActionUtils.isElementVisible(driver, element);
        } catch (Exception e) {
            logger.debug("Elemento no visible: {}", locator);
            return false;
        }
    }

    /**
     * Verifica si un elemento está habilitado.
     * 
     * @param locator el localizador del elemento
     * @return true si el elemento está habilitado, false en caso contrario
     */
    protected boolean isElementEnabled(By locator) {
        try {
            WebElement element = findElement(locator);
            return ActionUtils.isElementEnabled(driver, element);
        } catch (Exception e) {
            logger.debug("Elemento no habilitado: {}", locator);
            return false;
        }
    }

    /**
     * Hace doble click en un elemento.
     * 
     * @param locator el localizador del elemento
     */
    protected void doubleClick(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        ActionUtils.doubleClick(driver, element);
    }

    /**
     * Hace click derecho en un elemento.
     * 
     * @param locator el localizador del elemento
     */
    protected void rightClick(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        ActionUtils.rightClick(driver, element);
    }

    /**
     * Mueve el mouse sobre un elemento (hover).
     * 
     * @param locator el localizador del elemento
     */
    protected void hover(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        ActionUtils.hover(driver, element);
    }

    /**
     * Espera una condición personalizada.
     * 
     * @param condition la condición a esperar
     * @param <T> el tipo de retorno de la condición
     * @return el resultado de la condición
     */
    protected <T> T waitForCondition(ExpectedCondition<T> condition) {
        return WaitUtils.waitForCondition(driver, condition);
    }

    /**
     * Espera un tiempo fijo (sleep).
     * 
     * @param milliseconds el tiempo a esperar en milisegundos
     */
    protected void sleep(long milliseconds) {
        WaitUtils.sleep(milliseconds);
    }

    /**
     * Espera un tiempo fijo en segundos.
     * 
     * @param seconds el tiempo a esperar en segundos
     */
    protected void sleepSeconds(int seconds) {
        WaitUtils.sleepSeconds(seconds);
    }

    /**
     * Obtiene el driver actual.
     * 
     * @return el WindowsDriver actual
     */
    protected WindowsDriver getDriver() {
        return driver;
    }

    /**
     * Método abstracto para verificar que la página está cargada.
     * Debe ser implementado por cada Page Object específico.
     * 
     * @return true si la página está cargada correctamente
     */
    public abstract boolean isPageLoaded();
}
