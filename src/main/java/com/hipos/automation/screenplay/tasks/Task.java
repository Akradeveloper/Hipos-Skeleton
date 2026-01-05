package com.hipos.automation.screenplay.tasks;

/**
 * Interfaz base para todas las tareas en el patrón Screenplay.
 * 
 * <p>Las tareas representan acciones de alto nivel que un Actor puede realizar,
 * típicamente compuestas de múltiples interacciones.</p>
 * 
 * <p>Esta interfaz es un alias para Task de Serenity BDD para compatibilidad.</p>
 * 
 * <p>Ejemplo de implementación:</p>
 * <pre>
 * public class Login implements net.serenitybdd.screenplay.Task {
 *     private String username;
 *     private String password;
 *     
 *     public static Login withCredentials(String username, String password) {
 *         return new Login(username, password);
 *     }
 *     
 *     public &lt;T extends Actor&gt; void performAs(T actor) {
 *         actor.attemptsTo(
 *             Type.theValue(username).into(USERNAME_FIELD),
 *             Type.theValue(password).into(PASSWORD_FIELD),
 *             Click.on(LOGIN_BUTTON)
 *         );
 *     }
 * }
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 * @see net.serenitybdd.screenplay.Task
 */
public interface Task extends net.serenitybdd.screenplay.Task {
    // Esta interfaz actúa como marcador para todas las tareas
    // La implementación real se hace a través de Task de Serenity
}
