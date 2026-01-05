package com.hipos.automation.screenplay.questions;

import com.hipos.automation.screenplay.abilities.BrowseTheApplication;
import com.hipos.automation.screenplay.targets.Target;
import com.hipos.automation.utils.WaitUtils;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebElement;

/**
 * Question de ejemplo para obtener el texto de un elemento.
 * 
 * <p>Este es un ejemplo de implementación de una Question en el patrón Screenplay.
 * Las Questions representan consultas sobre el estado de la aplicación.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor usuario = createActor("Usuario");
 * String text = usuario.asksFor(ElementTextQuestion.of(RESULT_DISPLAY));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class ElementTextQuestion implements Question<String> {

    private final Target target;

    /**
     * Constructor privado. Usar el método estático {@link #of(Target)}.
     * 
     * @param target el target del que obtener el texto
     */
    private ElementTextQuestion(Target target) {
        this.target = target;
    }

    /**
     * Crea una Question para obtener el texto del target especificado.
     * 
     * @param target el target del que obtener el texto
     * @return una instancia de ElementTextQuestion
     */
    public static ElementTextQuestion of(Target target) {
        return new ElementTextQuestion(target);
    }

    /**
     * Responde la pregunta obteniendo el texto del elemento.
     * 
     * @param actor el actor que hace la pregunta
     * @return el texto del elemento
     */
    @Override
    public String answeredBy(Actor actor) {
        BrowseTheApplication ability = actor.abilityTo(BrowseTheApplication.class);
        var driver = ability.getDriver();
        
        WebElement element = WaitUtils.waitForElementToBeVisible(driver, 
            driver.findElement(target.getLocator()));
        
        return element.getText();
    }

    /**
     * Obtiene el target de esta pregunta.
     * 
     * @return el target
     */
    public Target getTarget() {
        return target;
    }
}
