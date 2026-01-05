package com.hipos.automation.screenplay.questions;

import com.hipos.automation.screenplay.abilities.BrowseTheApplication;
import com.hipos.automation.screenplay.targets.Target;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.WebElement;

/**
 * Question de ejemplo para verificar si un elemento está visible.
 * 
 * <p>Este es un ejemplo de una Question que retorna un booleano
 * para verificar el estado de un elemento.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor usuario = createActor("Usuario");
 * boolean isVisible = usuario.asksFor(ElementVisibilityQuestion.of(LOGIN_BUTTON));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class ElementVisibilityQuestion implements Question<Boolean> {

    private final Target target;

    /**
     * Constructor privado. Usar el método estático {@link #of(Target)}.
     * 
     * @param target el target a verificar
     */
    private ElementVisibilityQuestion(Target target) {
        this.target = target;
    }

    /**
     * Crea una Question para verificar la visibilidad del target especificado.
     * 
     * @param target el target a verificar
     * @return una instancia de ElementVisibilityQuestion
     */
    public static ElementVisibilityQuestion of(Target target) {
        return new ElementVisibilityQuestion(target);
    }

    /**
     * Responde la pregunta verificando si el elemento está visible.
     * 
     * @param actor el actor que hace la pregunta
     * @return true si el elemento está visible, false en caso contrario
     */
    @Override
    public Boolean answeredBy(Actor actor) {
        BrowseTheApplication ability = actor.abilityTo(BrowseTheApplication.class);
        var driver = ability.getDriver();
        
        try {
            WebElement element = driver.findElement(target.getLocator());
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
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
