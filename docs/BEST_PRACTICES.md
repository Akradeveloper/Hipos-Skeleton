# Mejores Prácticas

Esta guía contiene recomendaciones y mejores prácticas para usar el proyecto de automatización.

## Cuándo Usar POM vs Screenplay

### Usa Page Object Model cuando:

- ✅ Proyecto pequeño o mediano
- ✅ Equipo con poca experiencia en automatización
- ✅ Necesitas implementar rápidamente
- ✅ La aplicación es relativamente simple
- ✅ El equipo está familiarizado con POM

### Usa Screenplay Pattern cuando:

- ✅ Proyecto grande y complejo
- ✅ Equipo experimentado
- ✅ Necesitas alta mantenibilidad
- ✅ Proyecto de larga duración
- ✅ Múltiples aplicaciones a automatizar

## Organización del Código

### Estructura Recomendada

```
src/
├── main/java/com/hipos/automation/
│   ├── config/          # Configuración
│   ├── driver/          # Gestión de drivers
│   ├── pages/           # Page Objects (POM)
│   ├── screenplay/      # Screenplay components
│   └── utils/           # Utilidades compartidas
└── test/java/com/hipos/automation/
    ├── base/            # Clases base para tests
    ├── pages/           # Page Objects específicos de tests
    ├── screenplay/      # Tasks, Questions, Targets
    └── tests/           # Tests
```

### Naming Conventions

#### Clases

```java
// Page Objects
LoginPage
DashboardPage
SettingsPage

// Tasks
LoginTask
CompleteCheckoutTask

// Questions
ElementTextQuestion
ElementVisibilityQuestion

// Targets
LoginTargets
CalculatorTargets
```

#### Métodos

```java
// Acciones - verbos
clickLogin()
typeUsername()
getResult()

// Verificaciones - is/has/should
isPageLoaded()
hasError()
shouldDisplayMessage()
```

#### Variables

```java
// Localizadores - descriptivos
private By loginButton = By.name("loginButton");
private By usernameField = By.name("username");

// Targets - UPPER_CASE
public static final Target LOGIN_BUTTON = ...
```

## Manejo de Esperas

### ✅ Buenas Prácticas

```java
// Esperar explícitamente
waitForElementToBeVisible(locator);
waitForElementToBeClickable(locator);

// Esperar condiciones específicas
waitForCondition(ExpectedConditions.textToBe(locator, "Expected"));

// Usar timeouts apropiados
WaitUtils.createLongWait(driver); // Para operaciones lentas
```

### ❌ Evitar

```java
// No usar sleep fijo
Thread.sleep(5000); // ❌

// No asumir tiempos
click(button);
// esperar... ¿cuánto? ❌
```

## Manejo de Errores

### ✅ Buenas Prácticas

```java
// Capturar y loggear errores
try {
    click(button);
} catch (AutomationException e) {
    logger.error("Error al hacer click", e);
    takeScreenshot("error_click");
    throw e;
}

// Usar excepciones personalizadas
throw new AutomationException("Mensaje descriptivo", cause);
```

### ❌ Evitar

```java
// No ignorar errores silenciosamente
try {
    click(button);
} catch (Exception e) {
    // ❌ Nada
}

// No usar excepciones genéricas
catch (Exception e) { // ❌ Muy genérico
```

## Reutilización de Código

### Page Object Model

```java
// ✅ Crear métodos reutilizables
public void fillForm(String username, String password) {
    typeUsername(username);
    typePassword(password);
}

// ✅ Componer acciones complejas
public void completeRegistration(UserData data) {
    fillPersonalInfo(data);
    fillAddress(data);
    submit();
}
```

### Screenplay Pattern

```java
// ✅ Componer tasks
public class CompleteRegistrationTask implements Task {
    @Override
    public void performAs(Actor actor) {
        actor.attemptsTo(
            FillPersonalInfoTask.with(data),
            FillAddressTask.with(data),
            SubmitFormTask.submit()
        );
    }
}
```

## Mantenibilidad

### ✅ Buenas Prácticas

1. **Centralizar localizadores**
   ```java
   // En una clase de Targets
   public class LoginTargets {
       public static final Target USERNAME = ...;
   }
   ```

2. **Usar constantes para valores**
   ```java
   private static final String DEFAULT_USERNAME = "admin";
   ```

3. **Documentar código complejo**
   ```java
   /**
    * Realiza una operación compleja que requiere múltiples pasos.
    * @param data los datos necesarios
    */
   ```

4. **Separar concerns**
   - Page Objects: Interacción con UI
   - Tests: Lógica de negocio y aserciones
   - Utils: Funciones auxiliares

### ❌ Evitar

1. **Código duplicado**
   ```java
   // ❌ Repetir código
   click(button1);
   click(button2);
   click(button3);
   ```

2. **Lógica de negocio en Page Objects**
   ```java
   // ❌ No hacer esto
   public void login() {
       if (isLoggedIn()) { // Lógica de negocio
           return;
       }
   }
   ```

## Anti-patrones a Evitar

### 1. God Object

```java
// ❌ Una clase que hace todo
public class ApplicationPage {
    // 100+ métodos
    // Mezcla de responsabilidades
}

// ✅ Separar en múltiples Page Objects
public class LoginPage { ... }
public class DashboardPage { ... }
public class SettingsPage { ... }
```

### 2. Hardcoded Values

```java
// ❌ Valores hardcodeados
click(By.name("Button1"));
sleep(5000);

// ✅ Usar constantes y configuración
click(LOGIN_BUTTON);
WaitUtils.sleepSeconds(config.getIntProperty("wait.time"));
```

### 3. Flaky Tests

```java
// ❌ Test frágil
@Test
public void test() {
    click(button);
    Thread.sleep(5000); // ¿Siempre suficiente?
    assertTrue(condition);
}

// ✅ Test robusto
@Test
public void test() {
    click(button);
    waitForCondition(ExpectedConditions.elementToBeVisible(result));
    assertTrue(condition);
}
```

### 4. Tests Acoplados

```java
// ❌ Tests que dependen de otros
@Test
public void testStep2() {
    // Asume que testStep1() ya se ejecutó
}

// ✅ Tests independientes
@Test
public void testStep2() {
    // Setup completo
    performStep1();
    performStep2();
    verify();
}
```

## Logging

### ✅ Buenas Prácticas

```java
// Loggear acciones importantes
logger.info("Iniciando login para usuario: {}", username);
logger.debug("Click en botón: {}", buttonName);
logger.error("Error al realizar operación", exception);
```

### Niveles de Log

- **ERROR**: Errores que requieren atención
- **WARN**: Advertencias, situaciones inesperadas
- **INFO**: Información general del flujo
- **DEBUG**: Detalles para debugging

## Screenshots

### ✅ Buenas Prácticas

```java
// Tomar screenshot en fallos
@AfterEach
public void tearDown() {
    if (hasTestFailed()) {
        takeScreenshot("FAILED_" + testName);
    }
}

// Screenshots en puntos críticos
public void performCriticalAction() {
    takeScreenshot("before_action");
    // ... acción ...
    takeScreenshot("after_action");
}
```

## Performance

### ✅ Optimizaciones

1. **Reutilizar drivers** cuando sea posible
2. **Usar esperas explícitas** en lugar de sleep
3. **Minimizar búsquedas de elementos** - cachear cuando sea posible
4. **Ejecutar tests en paralelo** cuando sea seguro

## Testing

### ✅ Buenas Prácticas

1. **Tests independientes** - Cada test debe poder ejecutarse solo
2. **Setup y teardown claros** - Limpiar después de cada test
3. **Aserciones claras** - Mensajes descriptivos
4. **Datos de prueba** - Usar datos de prueba, no producción

## Documentación

### ✅ Documentar

- Clases públicas
- Métodos complejos
- Decisiones de diseño
- Configuraciones no obvias

```java
/**
 * Realiza el login en la aplicación.
 * 
 * @param username el nombre de usuario
 * @param password la contraseña
 * @throws AutomationException si el login falla
 */
public void login(String username, String password) {
    // ...
}
```

## Recursos Adicionales

- [Guía de Page Object Model](PAGE_OBJECT_GUIDE.md)
- [Guía de Screenplay Pattern](SCREENPLAY_GUIDE.md)
- [Troubleshooting](TROUBLESHOOTING.md)
