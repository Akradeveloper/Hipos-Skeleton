package com.hipos.automation.driver;

import com.hipos.automation.config.ConfigManager;
import com.hipos.automation.exceptions.AutomationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

/**
 * Servicio para gestionar el proceso de WinAppDriver.
 * 
 * <p>Esta clase proporciona métodos para iniciar y detener el servicio
 * WinAppDriver, verificando que esté disponible antes de ejecutar los tests.</p>
 * 
 * <p>Nota: Esta clase asume que WinAppDriver está instalado y disponible
 * en el PATH del sistema o en la ruta especificada en la configuración.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * WinAppDriverService service = new WinAppDriverService();
 * service.start();
 * // ... ejecutar tests ...
 * service.stop();
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class WinAppDriverService {

    private static final Logger logger = LogManager.getLogger(WinAppDriverService.class);
    private static final ConfigManager configManager = ConfigManager.getInstance();
    private Process winAppDriverProcess;
    private String winAppDriverPath;
    private boolean isRunning = false;

    /**
     * Constructor que inicializa la ruta de WinAppDriver desde la configuración.
     */
    public WinAppDriverService() {
        winAppDriverPath = configManager.getAppiumProperty("winappdriver.path");
        if (winAppDriverPath == null || winAppDriverPath.trim().isEmpty()) {
            // Si no está configurado, asumir que está en el PATH
            winAppDriverPath = "WinAppDriver.exe";
        }
    }

    /**
     * Constructor con ruta personalizada de WinAppDriver.
     * 
     * @param winAppDriverPath la ruta completa al ejecutable de WinAppDriver
     */
    public WinAppDriverService(String winAppDriverPath) {
        this.winAppDriverPath = winAppDriverPath;
    }

    /**
     * Inicia el servicio WinAppDriver.
     * 
     * @throws AutomationException si no se puede iniciar el servicio
     */
    public void start() {
        if (isRunning) {
            logger.warn("WinAppDriver ya está en ejecución");
            return;
        }

        try {
            logger.info("Iniciando WinAppDriver desde: {}", winAppDriverPath);
            
            ProcessBuilder processBuilder = new ProcessBuilder(winAppDriverPath);
            processBuilder.redirectErrorStream(true);
            winAppDriverProcess = processBuilder.start();

            // Esperar un momento para que el servicio se inicie
            Thread.sleep(2000);

            // Verificar que el proceso esté ejecutándose
            if (winAppDriverProcess.isAlive()) {
                isRunning = true;
                logger.info("WinAppDriver iniciado correctamente");
            } else {
                throw new AutomationException("WinAppDriver no se pudo iniciar correctamente");
            }

        } catch (IOException e) {
            logger.error("Error al iniciar WinAppDriver", e);
            throw new AutomationException("No se pudo iniciar WinAppDriver: " + e.getMessage(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Interrupción al iniciar WinAppDriver", e);
            throw new AutomationException("Interrupción al iniciar WinAppDriver", e);
        }
    }

    /**
     * Detiene el servicio WinAppDriver.
     */
    public void stop() {
        if (!isRunning || winAppDriverProcess == null) {
            logger.warn("WinAppDriver no está en ejecución");
            return;
        }

        try {
            logger.info("Deteniendo WinAppDriver...");
            
            if (winAppDriverProcess.isAlive()) {
                winAppDriverProcess.destroy();
                
                // Esperar a que el proceso termine (máximo 5 segundos)
                boolean terminated = winAppDriverProcess.waitFor(5, TimeUnit.SECONDS);
                
                if (!terminated) {
                    logger.warn("WinAppDriver no terminó en el tiempo esperado. Forzando cierre...");
                    winAppDriverProcess.destroyForcibly();
                }
            }
            
            isRunning = false;
            logger.info("WinAppDriver detenido correctamente");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Interrupción al detener WinAppDriver", e);
        } catch (Exception e) {
            logger.error("Error al detener WinAppDriver", e);
        } finally {
            winAppDriverProcess = null;
        }
    }

    /**
     * Verifica si el servicio WinAppDriver está en ejecución.
     * 
     * @return true si está en ejecución, false en caso contrario
     */
    public boolean isRunning() {
        if (winAppDriverProcess != null && winAppDriverProcess.isAlive()) {
            isRunning = true;
        } else {
            isRunning = false;
        }
        return isRunning;
    }

    /**
     * Verifica si WinAppDriver está disponible en el puerto por defecto.
     * 
     * @return true si está disponible, false en caso contrario
     */
    public boolean isAvailable() {
        java.net.HttpURLConnection connection = null;
        try {
            String serverUrl = configManager.getAppiumProperty("appium.server.url", "http://127.0.0.1:4723");
            java.net.URL url = new java.net.URL(serverUrl);
            
            connection = (java.net.HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(2000);
            connection.setReadTimeout(2000);
            int responseCode = connection.getResponseCode();
            return responseCode == 200 || responseCode == 405; // 405 Method Not Allowed también indica que el servidor está activo
        } catch (Exception e) {
            logger.debug("WinAppDriver no está disponible: {}", e.getMessage());
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    /**
     * Obtiene la ruta de WinAppDriver configurada.
     * 
     * @return la ruta de WinAppDriver
     */
    public String getWinAppDriverPath() {
        return winAppDriverPath;
    }
}
