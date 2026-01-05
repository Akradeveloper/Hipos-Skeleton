package com.hipos.automation.screenplay.interactions;

import com.hipos.automation.utils.WaitUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Interacción para esperar un tiempo determinado.
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * actor.attemptsTo(Wait.forSeconds(5));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class Wait implements Interaction {

    private static final Logger logger = LogManager.getLogger(Wait.class);
    private final long milliseconds;

    /**
     * Constructor privado. Usar los métodos estáticos para crear instancias.
     * 
     * @param milliseconds el tiempo a esperar en milisegundos
     */
    private Wait(long milliseconds) {
        this.milliseconds = milliseconds;
    }

    /**
     * Crea una interacción de espera por un número de segundos.
     * 
     * @param seconds el número de segundos a esperar
     * @return una instancia de Wait
     */
    public static Wait forSeconds(int seconds) {
        return new Wait(seconds * 1000L);
    }

    /**
     * Crea una interacción de espera por un número de milisegundos.
     * 
     * @param milliseconds el número de milisegundos a esperar
     * @return una instancia de Wait
     */
    public static Wait forMilliseconds(long milliseconds) {
        return new Wait(milliseconds);
    }

    /**
     * Ejecuta la interacción de espera.
     * 
     * @param actor el actor que realiza la interacción
     */
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        logger.debug("Actor {} espera {} milisegundos", actor.getName(), milliseconds);
        WaitUtils.sleep(milliseconds);
    }

    /**
     * Obtiene el tiempo de espera en milisegundos.
     * 
     * @return el tiempo en milisegundos
     */
    public long getMilliseconds() {
        return milliseconds;
    }
}
