package com.hipos.automation.screenplay.targets;

import org.openqa.selenium.By;

/**
 * Representa un elemento objetivo (target) en la interfaz de usuario.
 * 
 * <p>Los Targets encapsulan los localizadores de elementos, proporcionando
 * una forma reutilizable y legible de referenciar elementos de la UI.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Target USERNAME_FIELD = Target.the("campo de usuario")
 *     .located(By.name("username"));
 * 
 * Target LOGIN_BUTTON = Target.the("botón de login")
 *     .located(By.id("loginBtn"));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class Target {

    private final String description;
    private final By locator;

    /**
     * Constructor privado. Usar el método estático {@link #the(String)} para crear instancias.
     * 
     * @param description descripción del elemento
     * @param locator el localizador del elemento
     */
    private Target(String description, By locator) {
        this.description = description;
        this.locator = locator;
    }

    /**
     * Crea un nuevo Target con una descripción.
     * 
     * @param description descripción legible del elemento
     * @return un TargetBuilder para especificar el localizador
     */
    public static TargetBuilder the(String description) {
        return new TargetBuilder(description);
    }

    /**
     * Obtiene la descripción del target.
     * 
     * @return la descripción del target
     */
    public String getDescription() {
        return description;
    }

    /**
     * Obtiene el localizador del target.
     * 
     * @return el localizador By
     */
    public By getLocator() {
        return locator;
    }

    /**
     * Obtiene una representación en cadena del target.
     * 
     * @return la descripción del target
     */
    @Override
    public String toString() {
        return description;
    }

    /**
     * Builder para crear instancias de Target.
     */
    public static class TargetBuilder {
        private final String description;

        /**
         * Constructor del builder.
         * 
         * @param description descripción del elemento
         */
        private TargetBuilder(String description) {
            this.description = description;
        }

        /**
         * Especifica el localizador del elemento.
         * 
         * @param locator el localizador By
         * @return una instancia de Target
         */
        public Target located(By locator) {
            return new Target(description, locator);
        }
    }
}
