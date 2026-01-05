# Solución de Problemas

Esta guía te ayudará a resolver problemas comunes que puedes encontrar al usar el proyecto.

## Problemas de Instalación

### WinAppDriver no se inicia

**Síntomas:**
- Error al iniciar WinAppDriver
- No se puede conectar al servidor

**Soluciones:**

1. **Verificar instalación**
   ```bash
   # Verificar que WinAppDriver esté instalado
   dir "C:\Program Files\Windows Application Driver"
   ```

2. **Iniciar manualmente**
   ```bash
   "C:\Program Files\Windows Application Driver\WinAppDriver.exe"
   ```

3. **Verificar puerto**
   - WinAppDriver usa el puerto 4723 por defecto
   - Verificar que no esté en uso: `netstat -an | findstr 4723`

4. **Permisos de administrador**
   - WinAppDriver puede requerir permisos de administrador
   - Ejecutar como administrador si es necesario

### Java no encontrado

**Síntomas:**
- Error: "java no se reconoce como comando"

**Soluciones:**

1. **Verificar instalación de Java**
   ```bash
   java -version
   ```

2. **Configurar JAVA_HOME**
   ```bash
   # Windows
   set JAVA_HOME=C:\Program Files\Java\jdk-11
   set PATH=%JAVA_HOME%\bin;%PATH%
   ```

3. **Verificar en Maven**
   ```bash
   mvn -version
   ```

## Problemas de Conexión

### No se puede conectar a WinAppDriver

**Síntomas:**
- `Connection refused`
- `Unable to create new remote session`

**Soluciones:**

1. **Verificar que WinAppDriver esté corriendo**
   - Abrir navegador: http://127.0.0.1:4723
   - Debería mostrar información del servidor

2. **Verificar URL en configuración**
   ```properties
   appium.server.url=http://127.0.0.1:4723
   ```

3. **Verificar firewall**
   - Permitir WinAppDriver en el firewall de Windows

4. **Verificar que no haya otro proceso usando el puerto**
   ```bash
   netstat -ano | findstr :4723
   ```

### Timeout al conectar

**Síntomas:**
- `Timeout waiting for driver`

**Soluciones:**

1. **Aumentar timeout**
   ```properties
   appium.new.command.timeout=600
   ```

2. **Verificar que la aplicación se inicie correctamente**
   - Probar iniciar la aplicación manualmente

3. **Verificar capabilities**
   - Asegurarse de que el App ID o ruta sean correctos

## Problemas de Localizadores

### Elemento no encontrado

**Síntomas:**
- `NoSuchElementException`
- `Element not found`

**Soluciones:**

1. **Verificar el localizador**
   ```java
   // Usar herramientas como Inspect.exe para verificar
   By.name("ButtonName") // Verificar que el nombre sea correcto
   ```

2. **Esperar a que el elemento aparezca**
   ```java
   waitForElementToBeVisible(locator);
   ```

3. **Verificar que la aplicación esté en el estado correcto**
   - Asegurarse de que la página/pantalla esté cargada

4. **Usar diferentes estrategias de localización**
   ```java
   // Probar diferentes localizadores
   By.name("ButtonName")
   By.id("accessibilityId")
   By.xpath("//Button[@Name='ButtonName']")
   ```

### Localizador funciona intermitentemente

**Síntomas:**
- Test pasa a veces, falla otras veces

**Soluciones:**

1. **Añadir esperas explícitas**
   ```java
   waitForElementToBeClickable(locator);
   ```

2. **Evitar sleep fijos**
   ```java
   // ❌ Malo
   Thread.sleep(5000);
   
   // ✅ Bueno
   waitForElementToBeVisible(locator);
   ```

3. **Verificar timing de la aplicación**
   - Algunas aplicaciones pueden tener animaciones o delays

## Problemas de Timing

### Elemento no está listo a tiempo

**Síntomas:**
- `ElementNotInteractableException`
- `Element is not clickable`

**Soluciones:**

1. **Aumentar timeouts**
   ```properties
   appium.explicit.wait=60
   ```

2. **Usar esperas específicas**
   ```java
   waitForElementToBeClickable(locator);
   ```

3. **Esperar condiciones específicas**
   ```java
   waitForCondition(ExpectedConditions.elementToBeClickable(locator));
   ```

### Test es demasiado lento

**Síntomas:**
- Tests tardan mucho en ejecutarse

**Soluciones:**

1. **Optimizar esperas**
   - Usar esperas explícitas en lugar de sleep fijos
   - Reducir timeouts cuando sea seguro

2. **Minimizar búsquedas de elementos**
   - Cachear elementos cuando sea posible

3. **Ejecutar tests en paralelo**
   - Configurar Maven Surefire para ejecución paralela

## Errores Comunes

### Driver no inicializado

**Síntomas:**
- `Driver not initialized`

**Solución:**
```java
@BeforeEach
public void setUp() {
    DriverManager.getInstance().initializeDriver();
}
```

### Screenshot no se guarda

**Síntomas:**
- Screenshot no aparece en la carpeta

**Soluciones:**

1. **Verificar ruta**
   ```properties
   screenshot.path=screenshots
   ```

2. **Verificar permisos**
   - Asegurarse de tener permisos de escritura

3. **Crear directorio manualmente**
   ```bash
   mkdir screenshots
   ```

### Logs no aparecen

**Síntomas:**
- No se ven logs en consola o archivo

**Soluciones:**

1. **Verificar configuración de Log4j2**
   - Revisar `log4j2.xml`

2. **Verificar nivel de log**
   ```xml
   <Root level="DEBUG">
   ```

3. **Verificar que el directorio de logs exista**
   ```bash
   mkdir logs
   ```

## Debugging Tips

### Habilitar logging detallado

```properties
appium.log.level=DEBUG
```

```xml
<Logger name="com.hipos.automation" level="DEBUG"/>
```

### Tomar screenshots manualmente

```java
takeScreenshot("debug_point_1");
```

### Usar breakpoints

- Configurar breakpoints en el IDE
- Inspeccionar estado del driver y elementos

### Verificar estado de la aplicación

```java
// Verificar que la página esté cargada
assertTrue(page.isPageLoaded());

// Verificar visibilidad de elementos
assertTrue(isElementVisible(locator));
```

## Logs y Cómo Interpretarlos

### Logs de Appium

```
[Appium] Creating new WindowsDriver session
[Appium] Capabilities: {...}
```

**Interpretación:**
- Muestra las capabilities usadas
- Indica si la sesión se creó correctamente

### Logs del Proyecto

```
[INFO] Driver inicializado correctamente
[DEBUG] Buscando elemento con localizador: By.name("Button")
[ERROR] Error al hacer click en el elemento
```

**Interpretación:**
- INFO: Flujo normal
- DEBUG: Detalles para debugging
- ERROR: Problemas que requieren atención

## Recursos Adicionales

- [Documentación de WinAppDriver](https://github.com/Microsoft/WinAppDriver)
- [Documentación de Appium](https://appium.io/docs/)
- [Herramienta Inspect.exe](https://docs.microsoft.com/en-us/windows/win32/winauto/inspect-objects)

## Obtener Ayuda

Si no puedes resolver el problema:

1. Revisar los logs en `logs/automation.log`
2. Verificar la configuración
3. Consultar la documentación
4. Abrir un issue en el repositorio con:
   - Descripción del problema
   - Pasos para reproducir
   - Logs relevantes
   - Configuración usada
