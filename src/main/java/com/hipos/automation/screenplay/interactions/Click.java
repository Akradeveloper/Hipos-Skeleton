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
 * Interacción para hacer click en un elemento.
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * actor.attemptsTo(Click.on(LOGIN_BUTTON));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class Click implements Interaction {

    private static final Logger logger = LogManager.getLogger(Click.class);
    private final Target target;

    /**
     * Constructor privado. Usar el método estático {@link #on(Target)}.
     * 
     * @param target el target en el que hacer click
     */
    private Click(Target target) {
        this.target = target;
    }

    /**
     * Crea una interacción de click en el target especificado.
     * 
     * @param target el target en el que hacer click
     * @return una instancia de Click
     */
    public static Click on(Target target) {
        return new Click(target);
    }

    /**
     * Ejecuta la interacción de click.
     * 
     * @param actor el actor que realiza la interacción
     */
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        BrowseTheApplication ability = actor.abilityTo(BrowseTheApplication.class);
        WindowsDriver driver = ability.getDriver();
        
        logger.debug("Actor {} hace click en {}", actor.getName(), target);
        
        WebElement element = WaitUtils.waitForElementToBeClickable(driver, 
            driver.findElement(target.getLocator()));
        ActionUtils.click(driver, element);
    }

    /**
     * Obtiene el target de esta interacción.
     * 
     * @return el target
     */
    public Target getTarget() {
        return target;
    }
}
