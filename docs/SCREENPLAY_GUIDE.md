# Guía de Screenplay Pattern

Esta guía te enseñará cómo usar el patrón Screenplay en este proyecto.

## Introducción al Patrón

Screenplay Pattern es un patrón de diseño moderno que modela las interacciones del usuario como actores que realizan tareas en un escenario. Es altamente escalable y mantenible.

## Conceptos Fundamentales

### Actor (Actor)

El Actor representa al usuario que interactúa con la aplicación. Los actores tienen habilidades (Abilities) que les permiten realizar acciones.

```java
Actor usuario = createActor("Usuario");
```

### Abilities (Habilidades)

Las habilidades son capacidades que tiene un actor. La habilidad principal es `BrowseTheApplication`, que proporciona acceso al driver.

```java
Actor usuario = Actor.named("Usuario")
    .whoCan(BrowseTheApplication.asDefault());
```

### Tasks (Tareas)

Las tareas son acciones de alto nivel que un actor puede realizar. Están compuestas de múltiples interacciones.

```java
usuario.attemptsTo(LoginTask.withCredentials("user", "pass"));
```

### Questions (Preguntas)

Las preguntas permiten consultar el estado de la aplicación.

```java
String text = usuario.asksFor(ElementTextQuestion.of(TARGET));
```

### Interactions (Interacciones)

Las interacciones son acciones básicas como click, escribir texto, etc.

```java
usuario.attemptsTo(Click.on(BUTTON));
```

### Targets (Objetivos)

Los targets encapsulan los localizadores de elementos de forma reutilizable.

```java
Target LOGIN_BUTTON = Target.the("botón de login")
    .located(By.name("loginButton"));
```

## Crear un Actor

### Método Simple

```java
Actor usuario = createActor("Usuario");
```

### Método con Driver Específico

```java
WindowsDriver driver = DriverManager.getInstance().getDriver();
Actor usuario = ActorFactory.createActor("Usuario", driver);
```

## Crear Targets

Los targets deben estar en clases separadas para facilitar su reutilización:

```java
package com.hipos.automation.screenplay.targets;

import com.hipos.automation.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginTargets {
    public static final Target USERNAME_FIELD = 
        Target.the("campo de usuario")
            .located(By.name("username"));
    
    public static final Target PASSWORD_FIELD = 
        Target.the("campo de contraseña")
            .located(By.name("password"));
    
    public static final Target LOGIN_BUTTON = 
        Target.the("botón de login")
            .located(By.name("loginButton"));
}
```

## Crear Interactions

### Interacciones Disponibles

```java
// Click
Click.on(TARGET)

// Escribir texto
Type.theValue("texto").into(TARGET)

// Esperar
Wait.forSeconds(5)
Wait.forMilliseconds(1000)
```

### Crear una Interacción Personalizada

```java
public class Hover implements Interaction {
    private final Target target;
    
    private Hover(Target target) {
        this.target = target;
    }
    
    public static Hover over(Target target) {
        return new Hover(target);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        BrowseTheApplication ability = 
            actor.abilityTo(BrowseTheApplication.class);
        var driver = ability.getDriver();
        WebElement element = driver.findElement(target.getLocator());
        new Actions(driver).moveToElement(element).perform();
    }
}
```

## Crear Tasks

Las tasks representan acciones de alto nivel:

```java
public class LoginTask implements Task {
    private final String username;
    private final String password;
    
    private LoginTask(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    public static LoginTask withCredentials(String username, String password) {
        return instrumented(LoginTask.class, username, password);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Type.theValue(username).into(USERNAME_FIELD),
            Type.theValue(password).into(PASSWORD_FIELD),
            Click.on(LOGIN_BUTTON)
        );
    }
}
```

### Usar Tasks

```java
usuario.attemptsTo(
    LoginTask.withCredentials("usuario", "password")
);
```

## Crear Questions

Las questions permiten consultar el estado:

```java
public class ElementTextQuestion implements Question<String> {
    private final Target target;
    
    private ElementTextQuestion(Target target) {
        this.target = target;
    }
    
    public static ElementTextQuestion of(Target target) {
        return new ElementTextQuestion(target);
    }
    
    @Override
    public String answeredBy(Actor actor) {
        BrowseTheApplication ability = 
            actor.abilityTo(BrowseTheApplication.class);
        var driver = ability.getDriver();
        WebElement element = driver.findElement(target.getLocator());
        return element.getText();
    }
}
```

### Usar Questions

```java
String text = usuario.asksFor(
    ElementTextQuestion.of(RESULT_DISPLAY)
);

Boolean isVisible = usuario.asksFor(
    ElementVisibilityQuestion.of(BUTTON)
);
```

## Composición de Tareas Complejas

Las tasks pueden componerse de otras tasks e interacciones:

```java
public class CompleteCheckoutTask implements Task {
    private final String address;
    private final String paymentMethod;
    
    public static CompleteCheckoutTask withDetails(
            String address, String paymentMethod) {
        return instrumented(CompleteCheckoutTask.class, 
                          address, paymentMethod);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            FillShippingAddressTask.withAddress(address),
            SelectPaymentMethodTask.withMethod(paymentMethod),
            Click.on(CONFIRM_BUTTON),
            Wait.forSeconds(2),
            VerifyOrderConfirmationTask.displayed()
        );
    }
}
```

## Ejemplo Completo

```java
public class ShoppingScreenplayTest extends ScreenplayTestBase {
    private Actor cliente;
    
    @BeforeEach
    public void setUp() {
        cliente = createActor("Cliente");
    }
    
    @Test
    public void testCompletePurchase() {
        // El cliente navega y agrega productos
        cliente.attemptsTo(
            NavigateToStoreTask.open(),
            AddProductToCartTask.product("Laptop"),
            AddProductToCartTask.product("Mouse"),
            Click.on(VIEW_CART_BUTTON)
        );
        
        // El cliente verifica el carrito
        int itemCount = cliente.asksFor(
            CartItemCountQuestion.current()
        );
        assertEquals(2, itemCount);
        
        // El cliente completa la compra
        cliente.attemptsTo(
            CompleteCheckoutTask.withDetails(
                "123 Main St", 
                "Credit Card"
            )
        );
        
        // El cliente verifica la confirmación
        String confirmation = cliente.asksFor(
            OrderConfirmationQuestion.message()
        );
        assertNotNull(confirmation);
    }
}
```

## Organización del Código

```
src/test/java/com/hipos/automation/
├── screenplay/
│   ├── targets/
│   │   └── LoginTargets.java
│   ├── tasks/
│   │   └── LoginTask.java
│   └── questions/
│       └── ElementTextQuestion.java
└── tests/
    └── screenplay/
        └── LoginScreenplayTest.java
```

## Mejores Prácticas

1. **Un Target por elemento** - Centralizar en clases de Targets
2. **Tasks de alto nivel** - Representar acciones del usuario
3. **Questions para verificaciones** - No usar aserciones directas
4. **Composición de tasks** - Reutilizar tasks en otras tasks
5. **Nombres descriptivos** - Hacer el código auto-documentado
6. **Separar concerns** - Targets, Tasks, Questions en paquetes separados

## Ventajas del Screenplay Pattern

- ✅ **Código más legible**: "El usuario intenta hacer login"
- ✅ **Altamente reutilizable**: Tasks y Questions se pueden combinar
- ✅ **Fácil de mantener**: Cambios localizados
- ✅ **Escalable**: Ideal para proyectos grandes
- ✅ **Testable**: Cada componente se puede testear independientemente

## Comparación con Page Object Model

| Aspecto | POM | Screenplay |
|--------|-----|------------|
| Complejidad | Baja | Media-Alta |
| Curva de aprendizaje | Baja | Media |
| Escalabilidad | Media | Alta |
| Legibilidad | Buena | Excelente |
| Reutilización | Media | Alta |

## Siguiente Paso

- Compara con la [Guía de Page Object Model](PAGE_OBJECT_GUIDE.md)
- Revisa los [Ejemplos Avanzados](EXAMPLES.md)
- Consulta las [Mejores Prácticas](BEST_PRACTICES.md)
