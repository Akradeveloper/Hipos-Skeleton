package com.hipos.automation.screenplay.interactions;

import net.serenitybdd.screenplay.Performable;

/**
 * Interfaz base para todas las interacciones en el patrón Screenplay.
 * 
 * <p>Las interacciones representan acciones que un Actor puede realizar
 * en la interfaz de usuario.</p>
 * 
 * <p>Esta interfaz extiende Performable de Serenity BDD para compatibilidad,
 * pero también puede ser implementada directamente si no se usa Serenity.</p>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public interface Interaction extends Performable {
    // Esta interfaz actúa como marcador para todas las interacciones
    // La implementación real se hace a través de Performable de Serenity
}
