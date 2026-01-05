package com.hipos.automation.utils;

import org.apache.logging.log4j.LogManager;

/**
 * Utilidad para logging que proporciona acceso simplificado al logger de Log4j2.
 * 
 * <p>Esta clase actúa como un wrapper alrededor de Log4j2 para proporcionar
 * un punto de acceso centralizado al sistema de logging.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Logger logger = Logger.getLogger(MyClass.class);
 * logger.info("Mensaje informativo");
 * logger.error("Error ocurrido", exception);
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class Logger {

    /**
     * Obtiene un logger para la clase especificada.
     * 
     * @param clazz la clase para la cual obtener el logger
     * @return el logger para la clase especificada
     */
    public static org.apache.logging.log4j.Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    /**
     * Obtiene un logger con el nombre especificado.
     * 
     * @param name el nombre del logger
     * @return el logger con el nombre especificado
     */
    public static org.apache.logging.log4j.Logger getLogger(String name) {
        return LogManager.getLogger(name);
    }
}
