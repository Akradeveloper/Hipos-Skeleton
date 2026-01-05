package com.hipos.automation.screenplay.interactions;

import com.hipos.automation.screenplay.abilities.BrowseTheApplication;
import com.hipos.automation.screenplay.targets.Target;
import com.hipos.automation.utils.ActionUtils;
import com.hipos.automation.utils.WaitUtils;
import io.appium.java_client.windows.WindowsDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

/**
 * Interacción para escribir texto en un elemento.
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * actor.attemptsTo(Type.theValue("usuario123").into(USERNAME_FIELD));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class Type implements Interaction {

    private static final Logger logger = LogManager.getLogger(Type.class);
    private final String text;
    private final Target target;

    /**
     * Constructor privado. Usar el método estático {@link #theValue(String)}.
     * 
     * @param text el texto a escribir
     * @param target el target en el que escribir
     */
    private Type(String text, Target target) {
        this.text = text;
        this.target = target;
    }

    /**
     * Especifica el texto a escribir.
     * 
     * @param text el texto a escribir
     * @return un TypeBuilder para especificar el target
     */
    public static TypeBuilder theValue(String text) {
        return new TypeBuilder(text);
    }

    /**
     * Ejecuta la interacción de escritura.
     * 
     * @param actor el actor que realiza la interacción
     */
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        BrowseTheApplication ability = actor.abilityTo(BrowseTheApplication.class);
        WindowsDriver driver = ability.getDriver();
        
        logger.debug("Actor {} escribe '{}' en {}", actor.getName(), text, target);
        
        WebElement element = WaitUtils.waitForElementToBeVisible(driver, 
            driver.findElement(target.getLocator()));
        ActionUtils.typeText(driver, element, text);
    }

    /**
     * Obtiene el texto de esta interacción.
     * 
     * @return el texto
     */
    public String getText() {
        return text;
    }

    /**
     * Obtiene el target de esta interacción.
     * 
     * @return el target
     */
    public Target getTarget() {
        return target;
    }

    /**
     * Builder para crear instancias de Type.
     */
    public static class TypeBuilder {
        private final String text;

        /**
         * Constructor del builder.
         * 
         * @param text el texto a escribir
         */
        private TypeBuilder(String text) {
            this.text = text;
        }

        /**
         * Especifica el target en el que escribir.
         * 
         * @param target el target
         * @return una instancia de Type
         */
        public Type into(Target target) {
            return new Type(text, target);
        }
    }
}
