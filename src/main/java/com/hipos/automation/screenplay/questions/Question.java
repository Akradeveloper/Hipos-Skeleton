package com.hipos.automation.screenplay.questions;

/**
 * Interfaz base para todas las preguntas en el patrón Screenplay.
 * 
 * <p>Las preguntas representan consultas sobre el estado de la aplicación
 * que un Actor puede hacer para verificar condiciones.</p>
 * 
 * <p>Esta interfaz es un alias para Question de Serenity BDD para compatibilidad.</p>
 * 
 * <p>Ejemplo de implementación:</p>
 * <pre>
 * public class ElementText implements net.serenitybdd.screenplay.Question&lt;String&gt; {
 *     private Target target;
 *     
 *     public static ElementText of(Target target) {
 *         return new ElementText(target);
 *     }
 *     
 *     public String answeredBy(Actor actor) {
 *         BrowseTheApplication ability = actor.abilityTo(BrowseTheApplication.class);
 *         WebElement element = ability.getDriver().findElement(target.getLocator());
 *         return element.getText();
 *     }
 * }
 * </pre>
 * 
 * @param <T> el tipo de respuesta de la pregunta
 * @author Hipos Automation
 * @version 1.0.0
 * @see net.serenitybdd.screenplay.Question
 */
public interface Question<T> extends net.serenitybdd.screenplay.Question<T> {
    // Esta interfaz actúa como marcador para todas las preguntas
    // La implementación real se hace a través de Question de Serenity
}
