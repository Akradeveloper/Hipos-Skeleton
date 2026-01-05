# Guía de Page Object Model

Esta guía te enseñará cómo usar el patrón Page Object Model (POM) en este proyecto.

## Introducción al Patrón

El Page Object Model es un patrón de diseño que encapsula la información sobre los elementos de una página en una clase. Esto mejora la mantenibilidad y reutilización del código.

## Conceptos Fundamentales

### BasePage

Todas las páginas deben extender `BasePage`, que proporciona métodos comunes:

- `findElement(By locator)` - Buscar un elemento
- `click(By locator)` - Hacer click en un elemento
- `typeText(By locator, String text)` - Escribir texto
- `getText(By locator)` - Obtener texto de un elemento
- `isElementVisible(By locator)` - Verificar visibilidad
- Y muchos más...

## Estructura de BasePage

```java
public abstract class BasePage {
    protected WindowsDriver<WebElement> driver;
    
    // Métodos comunes disponibles para todas las páginas
    protected void click(By locator) { ... }
    protected void typeText(By locator, String text) { ... }
    // ...
    
    // Método abstracto que debe implementarse
    public abstract boolean isPageLoaded();
}
```

## Crear un Page Object

### Paso 1: Crear la Clase

```java
package com.hipos.automation.pages;

import com.hipos.automation.pages.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    // Localizadores
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.name("loginButton");
    
    // Implementar método abstracto
    @Override
    public boolean isPageLoaded() {
        return isElementVisible(loginButton);
    }
    
    // Métodos de acción
    public void typeUsername(String username) {
        typeText(usernameField, username);
    }
    
    public void typePassword(String password) {
        typeText(passwordField, password);
    }
    
    public void clickLogin() {
        click(loginButton);
    }
    
    // Método de alto nivel
    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }
}
```

### Paso 2: Usar el Page Object en Tests

```java
public class LoginTest extends TestBase {
    private LoginPage loginPage;
    
    @BeforeEach
    public void setUp() {
        loginPage = new LoginPage();
    }
    
    @Test
    public void testLogin() {
        loginPage.login("usuario", "password");
        assertTrue(loginPage.isLoggedIn());
    }
}
```

## Localizadores y Estrategias

### Tipos de Localizadores

El proyecto soporta todos los localizadores de Selenium:

```java
// Por nombre (recomendado para Windows apps)
By.name("ButtonName")

// Por Accessibility ID
By.id("accessibilityId")

// Por XPath
By.xpath("//Button[@Name='ButtonName']")

// Por clase
By.className("ClassName")

// Por tag
By.tagName("Button")
```

### Mejores Prácticas para Localizadores

1. **Usar Accessibility ID cuando sea posible**
   ```java
   By.id("uniqueAccessibilityId")
   ```

2. **Evitar XPath complejos**
   ```java
   // ❌ Malo
   By.xpath("//div[@class='container']/div[2]/button[3]")
   
   // ✅ Bueno
   By.name("SubmitButton")
   ```

3. **Usar nombres descriptivos**
   ```java
   // ❌ Malo
   private By btn1 = By.name("Button1");
   
   // ✅ Bueno
   private By submitButton = By.name("SubmitButton");
   ```

## Métodos de Acción

### Métodos Básicos

```java
// Click
click(locator);

// Escribir texto
typeText(locator, "texto");

// Obtener texto
String text = getText(locator);

// Verificar visibilidad
boolean isVisible = isElementVisible(locator);
```

### Métodos Avanzados

```java
// Doble click
doubleClick(locator);

// Click derecho
rightClick(locator);

// Hover
hover(locator);

// Presionar tecla
pressKey(locator, Keys.ENTER);
```

## Esperas

### Esperas Explícitas

```java
// Esperar que un elemento sea visible
waitForElementToBeVisible(locator);

// Esperar que un elemento sea clickeable
waitForElementToBeClickable(locator);

// Esperar que un elemento sea invisible
waitForElementToBeInvisible(locator);
```

### Esperas Personalizadas

```java
// Esperar una condición personalizada
waitForCondition(ExpectedConditions.textToBe(locator, "Expected Text"));
```

## Ejemplo Completo

```java
public class ShoppingCartPage extends BasePage {
    
    private By addToCartButton = By.name("AddToCart");
    private By cartIcon = By.name("CartIcon");
    private By checkoutButton = By.name("Checkout");
    private By itemCount = By.name("ItemCount");
    
    @Override
    public boolean isPageLoaded() {
        return isElementVisible(addToCartButton);
    }
    
    public void addItemToCart() {
        click(addToCartButton);
        waitForElementToBeVisible(cartIcon);
    }
    
    public void proceedToCheckout() {
        click(checkoutButton);
    }
    
    public int getItemCount() {
        String countText = getText(itemCount);
        return Integer.parseInt(countText);
    }
    
    public boolean isCartEmpty() {
        return getItemCount() == 0;
    }
}
```

## Mejores Prácticas

1. **Un Page Object por página/pantalla**
2. **Métodos de alto nivel que representen acciones del usuario**
3. **Localizadores privados y finales**
4. **Método `isPageLoaded()` para verificar carga**
5. **No incluir aserciones en Page Objects**
6. **Usar nombres descriptivos para métodos y variables**

## Organización del Código

```
src/test/java/com/hipos/automation/
├── pages/
│   ├── LoginPage.java
│   ├── DashboardPage.java
│   └── SettingsPage.java
└── tests/
    └── pom/
        ├── LoginTest.java
        └── DashboardTest.java
```

## Siguiente Paso

- Lee la [Guía de Screenplay Pattern](SCREENPLAY_GUIDE.md) para comparar ambos patrones
- Revisa los [Ejemplos Avanzados](EXAMPLES.md)
- Consulta las [Mejores Prácticas](BEST_PRACTICES.md)
