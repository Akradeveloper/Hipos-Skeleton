package com.hipos.automation.screenplay.actors;

import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.screenplay.abilities.BrowseTheApplication;
import io.appium.java_client.windows.WindowsDriver;
import net.serenitybdd.screenplay.Actor;

/**
 * Factory para crear actores con habilidades preconfiguradas.
 * 
 * <p>Esta clase proporciona métodos convenientes para crear actores
 * con la habilidad BrowseTheApplication ya configurada.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor actor = ActorFactory.createActor("Usuario");
 * actor.attemptsTo(Click.on(LOGIN_BUTTON));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class ActorFactory {

    /**
     * Crea un actor con la habilidad BrowseTheApplication usando el driver por defecto.
     * 
     * @param actorName el nombre del actor
     * @return un Actor configurado con BrowseTheApplication
     */
    public static Actor createActor(String actorName) {
        return Actor.named(actorName)
                .whoCan(BrowseTheApplication.asDefault());
    }

    /**
     * Crea un actor con la habilidad BrowseTheApplication usando un driver específico.
     * 
     * @param actorName el nombre del actor
     * @param driver el WindowsDriver a usar
     * @return un Actor configurado con BrowseTheApplication
     */
    public static Actor createActor(String actorName, WindowsDriver driver) {
        return Actor.named(actorName)
                .whoCan(BrowseTheApplication.withDriver(driver));
    }

    /**
     * Crea un actor con múltiples habilidades.
     * 
     * @param actorName el nombre del actor
     * @param abilities las habilidades a asignar al actor
     * @return un Actor configurado con las habilidades especificadas
     */
    public static Actor createActorWithAbilities(String actorName, net.serenitybdd.screenplay.Ability... abilities) {
        Actor actor = Actor.named(actorName);
        for (net.serenitybdd.screenplay.Ability ability : abilities) {
            actor = actor.whoCan(ability);
        }
        return actor;
    }
}
