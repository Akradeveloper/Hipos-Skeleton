package com.hipos.automation.utils;

import com.hipos.automation.config.AppiumConfig;
import com.hipos.automation.config.ConfigManager;
import com.hipos.automation.exceptions.AutomationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * Utilidades para manejar esperas explícitas e implícitas en automatización.
 * 
 * <p>Esta clase proporciona métodos helper para diferentes tipos de esperas,
 * incluyendo esperas explícitas, esperas de elementos, esperas de condiciones, etc.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * WaitUtils.waitForElementToBeVisible(driver, element);
 * WaitUtils.waitForCondition(driver, ExpectedConditions.elementToBeClickable(element));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class WaitUtils {

    private static final Logger logger = LogManager.getLogger(WaitUtils.class);
    private static final ConfigManager configManager = ConfigManager.getInstance();

    /**
     * Obtiene el timeout de espera explícita desde la configuración.
     * 
     * @return timeout en segundos
     */
    public static int getExplicitWaitTimeout() {
        return AppiumConfig.getExplicitWaitTimeout();
    }

    /**
     * Crea un WebDriverWait con el timeout por defecto.
     * 
     * @param driver el WebDriver
     * @return WebDriverWait configurado
     */
    public static WebDriverWait createWebDriverWait(WebDriver driver) {
        return new WebDriverWait(driver, getExplicitWaitTimeout());
    }

    /**
     * Crea un WebDriverWait con un timeout personalizado.
     * 
     * @param driver el WebDriver
     * @param timeoutInSeconds el timeout en segundos
     * @return WebDriverWait configurado
     */
    public static WebDriverWait createWebDriverWait(WebDriver driver, int timeoutInSeconds) {
        return new WebDriverWait(driver, timeoutInSeconds);
    }

    /**
     * Espera hasta que un elemento sea visible.
     * 
     * @param driver el WebDriver
     * @param element el elemento a esperar
     * @return el elemento visible
     * @throws AutomationException si el elemento no se vuelve visible en el tiempo esperado
     */
    public static WebElement waitForElementToBeVisible(WebDriver driver, WebElement element) {
        logger.debug("Esperando que el elemento sea visible...");
        WebDriverWait wait = createWebDriverWait(driver);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Espera hasta que un elemento sea clickeable.
     * 
     * @param driver el WebDriver
     * @param element el elemento a esperar
     * @return el elemento clickeable
     * @throws AutomationException si el elemento no se vuelve clickeable en el tiempo esperado
     */
    public static WebElement waitForElementToBeClickable(WebDriver driver, WebElement element) {
        logger.debug("Esperando que el elemento sea clickeable...");
        WebDriverWait wait = createWebDriverWait(driver);
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Espera hasta que un elemento sea invisible o no esté presente.
     * 
     * @param driver el WebDriver
     * @param element el elemento a esperar
     * @return true si el elemento se vuelve invisible
     */
    public static boolean waitForElementToBeInvisible(WebDriver driver, WebElement element) {
        logger.debug("Esperando que el elemento sea invisible...");
        WebDriverWait wait = createWebDriverWait(driver);
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Espera hasta que una condición se cumpla.
     * 
     * @param driver el WebDriver
     * @param condition la condición a esperar
     * @param <T> el tipo de retorno de la condición
     * @return el resultado de la condición
     * @throws AutomationException si la condición no se cumple en el tiempo esperado
     */
    public static <T> T waitForCondition(WebDriver driver, ExpectedCondition<T> condition) {
        logger.debug("Esperando condición...");
        WebDriverWait wait = createWebDriverWait(driver);
        return wait.until(condition);
    }

    /**
     * Espera hasta que una condición personalizada se cumpla usando FluentWait.
     * 
     * @param driver el WebDriver
     * @param condition la función condición
     * @param <T> el tipo de retorno de la condición
     * @return el resultado de la condición
     */
    public static <T> T waitForCondition(WebDriver driver, Function<WebDriver, T> condition) {
        return waitForCondition(driver, condition, getExplicitWaitTimeout());
    }

    /**
     * Espera hasta que una condición personalizada se cumpla usando FluentWait con timeout personalizado.
     * 
     * @param driver el WebDriver
     * @param condition la función condición
     * @param timeoutInSeconds el timeout en segundos
     * @param <T> el tipo de retorno de la condición
     * @return el resultado de la condición
     */
    public static <T> T waitForCondition(WebDriver driver, Function<WebDriver, T> condition, int timeoutInSeconds) {
        logger.debug("Esperando condición personalizada con timeout de {} segundos...", timeoutInSeconds);
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(timeoutInSeconds, TimeUnit.SECONDS)
                .pollingEvery(500, TimeUnit.MILLISECONDS)
                .ignoring(Exception.class);
        return wait.until(condition);
    }

    /**
     * Espera un tiempo fijo (sleep).
     * 
     * <p>Nota: Se recomienda evitar el uso de sleep fijo cuando sea posible.
     * Preferir esperas explícitas o implícitas.</p>
     * 
     * @param milliseconds el tiempo a esperar en milisegundos
     */
    public static void sleep(long milliseconds) {
        try {
            logger.debug("Esperando {} milisegundos...", milliseconds);
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Interrupción durante el sleep", e);
        }
    }

    /**
     * Espera un tiempo fijo en segundos.
     * 
     * @param seconds el tiempo a esperar en segundos
     */
    public static void sleepSeconds(int seconds) {
        sleep(seconds * 1000L);
    }

    /**
     * Espera usando el timeout corto configurado.
     * 
     * @param driver el WebDriver
     * @return WebDriverWait con timeout corto
     */
    public static WebDriverWait createShortWait(WebDriver driver) {
        int shortTimeout = configManager.getIntProperty("short.timeout", 5);
        return new WebDriverWait(driver, shortTimeout);
    }

    /**
     * Espera usando el timeout largo configurado.
     * 
     * @param driver el WebDriver
     * @return WebDriverWait con timeout largo
     */
    public static WebDriverWait createLongWait(WebDriver driver) {
        int longTimeout = configManager.getIntProperty("long.timeout", 60);
        return new WebDriverWait(driver, longTimeout);
    }
}
