# Guía de Configuración

Esta guía explica todas las opciones de configuración disponibles en el proyecto.

## Archivos de Configuración

El proyecto usa dos archivos principales de configuración:

- `src/main/resources/config/application.properties` - Configuración general
- `src/main/resources/config/appium.properties` - Configuración de Appium

## Configuración General (application.properties)

### Entorno

```properties
# Entorno de ejecución (dev, test, prod)
environment=dev
```

### Rutas

```properties
# Ruta base para logs
log.base.path=logs

# Ruta para screenshots
screenshot.path=screenshots
```

### Timeouts

```properties
# Timeout por defecto en segundos
default.timeout=30

# Timeout corto en segundos
short.timeout=5

# Timeout largo en segundos
long.timeout=60
```

### Screenshots

```properties
# Habilitar screenshots automáticos en fallos
screenshot.on.failure=true

# Formato de fecha para logs y screenshots
date.format=yyyy-MM-dd_HH-mm-ss
```

## Configuración de Appium (appium.properties)

### Servidor

```properties
# URL del servidor WinAppDriver
appium.server.url=http://127.0.0.1:4723

# Ruta al ejecutable de WinAppDriver (opcional)
# winappdriver.path=C:\\Program Files\\Windows Application Driver\\WinAppDriver.exe
```

### Platform y Device

```properties
# Platform Name
appium.platform.name=Windows

# Device Name
appium.device.name=WindowsPC
```

### Timeouts

```properties
# New Command Timeout (segundos)
appium.new.command.timeout=300

# Implicit Wait Timeout (milisegundos)
appium.implicit.wait=5000

# Explicit Wait Timeout (segundos)
appium.explicit.wait=30

# Page Load Timeout (segundos)
appium.page.load.timeout=30

# Script Timeout (segundos)
appium.script.timeout=30
```

### Capabilities Adicionales

```properties
# Capabilities adicionales (formato: key=value, separadas por comas)
# appium.additional.capabilities=app=Microsoft.WindowsCalculator_8wekyb3d8bbwe!App
```

### Logging

```properties
# Habilitar logs de Appium
appium.log.enabled=true

# Nivel de log (ALL, DEBUG, INFO, WARN, ERROR)
appium.log.level=INFO
```

## Variables de Entorno

También puedes usar variables de entorno. El proyecto las leerá automáticamente si están definidas.

```bash
# Windows PowerShell
$env:APPIUM_SERVER_URL="http://127.0.0.1:4723"
$env:APPIUM_PLATFORM_NAME="Windows"

# Windows CMD
set APPIUM_SERVER_URL=http://127.0.0.1:4723
set APPIUM_PLATFORM_NAME=Windows
```

## Perfiles de Configuración

Puedes crear diferentes perfiles para diferentes entornos:

### Desarrollo (application-dev.properties)

```properties
environment=dev
default.timeout=30
appium.server.url=http://127.0.0.1:4723
```

### Testing (application-test.properties)

```properties
environment=test
default.timeout=60
appium.server.url=http://test-server:4723
```

### Producción (application-prod.properties)

```properties
environment=prod
default.timeout=90
appium.server.url=http://prod-server:4723
```

## Configuración de Aplicaciones Específicas

### Inicializar Driver para una App

```java
// Por App ID (UWP apps)
DriverManager.getInstance().initializeDriverForApp(
    "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App"
);

// Por ruta de ejecutable (Desktop apps)
DriverManager.getInstance().initializeDriverForDesktopApp(
    "C:\\Path\\To\\Application.exe"
);
```

### Capabilities Personalizadas

```java
Map<String, Object> customCaps = new HashMap<>();
customCaps.put("app", "Microsoft.WindowsCalculator_8wekyb3d8bbwe!App");
customCaps.put("deviceName", "MyDevice");

DesiredCapabilities capabilities = 
    AppiumConfig.getCustomCapabilities(customCaps);
DriverManager.getInstance().initializeDriver(capabilities);
```

## Configuración de Logging

El logging se configura en `src/main/resources/log4j2.xml`:

```xml
<Loggers>
    <Root level="INFO">
        <AppenderRef ref="Console"/>
        <AppenderRef ref="FileAppender"/>
    </Root>
    
    <Logger name="com.hipos.automation" level="DEBUG"/>
</Loggers>
```

### Niveles de Log

- **ALL**: Todos los logs
- **DEBUG**: Información detallada para debugging
- **INFO**: Información general
- **WARN**: Advertencias
- **ERROR**: Solo errores

## Ejemplos de Configuración

### Configuración Mínima

```properties
# appium.properties
appium.server.url=http://127.0.0.1:4723
appium.platform.name=Windows
```

### Configuración Completa

```properties
# application.properties
environment=dev
default.timeout=30
screenshot.on.failure=true

# appium.properties
appium.server.url=http://127.0.0.1:4723
appium.platform.name=Windows
appium.device.name=WindowsPC
appium.implicit.wait=5000
appium.explicit.wait=30
appium.log.enabled=true
appium.log.level=INFO
```

## Acceso a Configuración en Código

```java
// Obtener configuración
ConfigManager config = ConfigManager.getInstance();
String serverUrl = config.getAppiumProperty("appium.server.url");
int timeout = config.getIntProperty("default.timeout", 30);
boolean screenshotOnFailure = config.getBooleanProperty("screenshot.on.failure", true);
```

## Recargar Configuración

```java
ConfigManager.getInstance().reloadProperties();
```

## Mejores Prácticas

1. **No hardcodear valores** - Usar archivos de configuración
2. **Usar variables de entorno** - Para información sensible
3. **Separar por entorno** - Diferentes configs para dev/test/prod
4. **Documentar opciones** - Comentar configuraciones no obvias
5. **Validar configuración** - Verificar valores al inicio

## Troubleshooting

### Problema: No se puede conectar a WinAppDriver

**Solución**: Verificar que:
- WinAppDriver esté corriendo
- La URL en `appium.server.url` sea correcta
- No haya firewall bloqueando la conexión

### Problema: Timeouts muy cortos

**Solución**: Aumentar los valores de timeout en `appium.properties`

### Problema: Screenshots no se guardan

**Solución**: Verificar que:
- La ruta en `screenshot.path` sea válida
- Tengas permisos de escritura en esa ruta
