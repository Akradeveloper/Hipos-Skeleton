package com.hipos.automation.exceptions;

/**
 * Excepción personalizada para errores de automatización.
 * 
 * <p>Esta excepción se utiliza para encapsular errores específicos
 * que ocurren durante la automatización de aplicaciones Windows.</p>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class AutomationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva excepción de automatización sin mensaje.
     */
    public AutomationException() {
        super();
    }

    /**
     * Construye una nueva excepción de automatización con el mensaje especificado.
     * 
     * @param message el mensaje de error
     */
    public AutomationException(String message) {
        super(message);
    }

    /**
     * Construye una nueva excepción de automatización con el mensaje y la causa especificados.
     * 
     * @param message el mensaje de error
     * @param cause la causa de la excepción
     */
    public AutomationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construye una nueva excepción de automatización con la causa especificada.
     * 
     * @param cause la causa de la excepción
     */
    public AutomationException(Throwable cause) {
        super(cause);
    }
}
