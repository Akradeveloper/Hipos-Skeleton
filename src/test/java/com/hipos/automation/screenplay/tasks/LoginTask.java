package com.hipos.automation.screenplay.tasks;

import com.hipos.automation.screenplay.interactions.Click;
import com.hipos.automation.screenplay.interactions.Type;
import com.hipos.automation.screenplay.targets.Target;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Task de ejemplo para realizar login en una aplicación.
 * 
 * <p>Este es un ejemplo de implementación de una Task en el patrón Screenplay.
 * Las Tasks representan acciones de alto nivel compuestas de múltiples interacciones.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor usuario = createActor("Usuario");
 * usuario.attemptsTo(LoginTask.withCredentials("usuario", "password"));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class LoginTask implements Task {

    private final String username;
    private final String password;
    
    // Targets - estos deberían estar en una clase separada en un proyecto real
    private static final Target USERNAME_FIELD = Target.the("campo de usuario")
            .located(By.name("username"));
    private static final Target PASSWORD_FIELD = Target.the("campo de contraseña")
            .located(By.name("password"));
    private static final Target LOGIN_BUTTON = Target.the("botón de login")
            .located(By.name("loginButton"));

    /**
     * Constructor privado. Usar el método estático {@link #withCredentials(String, String)}.
     * 
     * @param username el nombre de usuario
     * @param password la contraseña
     */
    private LoginTask(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Crea una Task de login con las credenciales especificadas.
     * 
     * @param username el nombre de usuario
     * @param password la contraseña
     * @return una instancia de LoginTask
     */
    public static LoginTask withCredentials(String username, String password) {
        return instrumented(LoginTask.class, username, password);
    }

    /**
     * Ejecuta la tarea de login.
     * 
     * @param actor el actor que realiza la tarea
     */
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Type.theValue(username).into(USERNAME_FIELD),
            Type.theValue(password).into(PASSWORD_FIELD),
            Click.on(LOGIN_BUTTON)
        );
    }
}
