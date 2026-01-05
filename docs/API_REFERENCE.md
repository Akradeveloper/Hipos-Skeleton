# Referencia de API

Esta documentación se genera automáticamente desde JavaDoc. Para generar la documentación completa:

```bash
mvn javadoc:javadoc
```

La documentación se encontrará en `target/site/apidocs/`

## Clases Principales

### ConfigManager

Gestor de configuración para cargar y acceder a propiedades.

**Métodos principales:**
- `getInstance()` - Obtiene la instancia única
- `getProperty(String key)` - Obtiene una propiedad
- `getIntProperty(String key, int defaultValue)` - Obtiene propiedad como entero
- `getBooleanProperty(String key, boolean defaultValue)` - Obtiene propiedad como booleano

### DriverManager

Gestor de drivers para manejar instancias de WindowsDriver.

**Métodos principales:**
- `getInstance()` - Obtiene la instancia única
- `initializeDriver()` - Inicializa el driver
- `getDriver()` - Obtiene el driver actual
- `quitDriver()` - Cierra el driver

### BasePage

Clase base para todos los Page Objects.

**Métodos principales:**
- `click(By locator)` - Hace click en un elemento
- `typeText(By locator, String text)` - Escribe texto
- `getText(By locator)` - Obtiene el texto de un elemento
- `isElementVisible(By locator)` - Verifica visibilidad

### WaitUtils

Utilidades para manejar esperas.

**Métodos principales:**
- `waitForElementToBeVisible(WebDriver, WebElement)` - Espera visibilidad
- `waitForElementToBeClickable(WebDriver, WebElement)` - Espera que sea clickeable
- `createWebDriverWait(WebDriver)` - Crea un WebDriverWait

### ActionUtils

Utilidades para realizar acciones comunes.

**Métodos principales:**
- `click(WebDriver, WebElement)` - Hace click
- `typeText(WebDriver, WebElement, String)` - Escribe texto
- `doubleClick(WebDriver, WebElement)` - Doble click

## Screenplay Pattern

### ActorFactory

Factory para crear actores.

**Métodos:**
- `createActor(String name)` - Crea un actor con driver por defecto

### Target

Representa un elemento objetivo en la UI.

**Métodos:**
- `the(String description)` - Crea un target con descripción
- `located(By locator)` - Especifica el localizador

### Interactions

#### Click

```java
Click.on(Target)
```

#### Type

```java
Type.theValue("text").into(Target)
```

#### Wait

```java
Wait.forSeconds(5)
Wait.forMilliseconds(1000)
```

### Tasks

Las tasks implementan la interfaz `Task` y deben tener un método `performAs(Actor)`.

### Questions

Las questions implementan la interfaz `Question<T>` y deben tener un método `answeredBy(Actor)`.

## Generar Documentación Completa

Para ver la documentación completa de todas las clases, métodos y parámetros:

```bash
mvn javadoc:javadoc
```

Luego abre `target/site/apidocs/index.html` en tu navegador.
