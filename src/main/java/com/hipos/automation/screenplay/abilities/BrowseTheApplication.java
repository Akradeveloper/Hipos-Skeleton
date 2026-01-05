package com.hipos.automation.screenplay.abilities;

import com.hipos.automation.driver.DriverManager;
import io.appium.java_client.windows.WindowsDriver;
import net.serenitybdd.screenplay.Ability;

/**
 * Habilidad que permite a un Actor interactuar con la aplicación Windows.
 * 
 * <p>Esta es la habilidad principal que proporciona acceso al WindowsDriver
 * para que los actores puedan realizar interacciones con la aplicación.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor actor = Actor.named("Usuario")
 *     .whoCan(BrowseTheApplication.withDriver(driver));
 * 
 * WindowsDriver driver = actor.abilityTo(BrowseTheApplication.class).getDriver();
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class BrowseTheApplication implements Ability {

    private final WindowsDriver driver;

    /**
     * Constructor privado. Usar el método estático {@link #withDriver(WindowsDriver)}.
     * 
     * @param driver el WindowsDriver a usar
     */
    private BrowseTheApplication(WindowsDriver driver) {
        this.driver = driver;
    }

    /**
     * Crea una instancia de BrowseTheApplication con un driver específico.
     * 
     * @param driver el WindowsDriver a usar
     * @return una instancia de BrowseTheApplication
     */
    public static BrowseTheApplication withDriver(WindowsDriver driver) {
        return new BrowseTheApplication(driver);
    }

    /**
     * Crea una instancia de BrowseTheApplication usando el driver de DriverManager.
     * 
     * @return una instancia de BrowseTheApplication
     */
    public static BrowseTheApplication asDefault() {
        return new BrowseTheApplication(DriverManager.getInstance().getDriver());
    }

    /**
     * Obtiene el WindowsDriver asociado a esta habilidad.
     * 
     * @return el WindowsDriver
     */
    public WindowsDriver getDriver() {
        return driver;
    }
}
