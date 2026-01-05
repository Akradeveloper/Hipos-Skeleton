# Ejemplos Avanzados

Esta guía contiene ejemplos avanzados y casos de uso complejos para ambos patrones.

## Ejemplos de Page Object Model

### Manejo de Ventanas Múltiples

```java
public class MultiWindowPage extends BasePage {
    
    public void switchToWindow(String windowTitle) {
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            driver.switchTo().window(handle);
            if (driver.getTitle().equals(windowTitle)) {
                return;
            }
        }
        throw new AutomationException("Window not found: " + windowTitle);
    }
    
    public void closeCurrentWindow() {
        driver.close();
        // Volver a la ventana principal
        switchToMainWindow();
    }
}
```

### Flujos de Trabajo Complejos

```java
public class ShoppingWorkflowPage extends BasePage {
    
    private ProductListPage productListPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    
    public void completePurchase(Product product, PaymentInfo payment) {
        // Navegar y agregar producto
        productListPage = new ProductListPage();
        productListPage.searchProduct(product.getName());
        productListPage.addToCart(product);
        
        // Ir al carrito
        cartPage = new CartPage();
        cartPage.verifyProductInCart(product);
        cartPage.proceedToCheckout();
        
        // Completar checkout
        checkoutPage = new CheckoutPage();
        checkoutPage.fillPaymentInfo(payment);
        checkoutPage.confirmOrder();
    }
}
```

### Manejo de Elementos Dinámicos

```java
public class DynamicTablePage extends BasePage {
    
    public WebElement findRowByText(String searchText) {
        List<WebElement> rows = findElements(By.tagName("Row"));
        for (WebElement row : rows) {
            if (row.getText().contains(searchText)) {
                return row;
            }
        }
        throw new AutomationException("Row not found: " + searchText);
    }
    
    public void clickButtonInRow(String rowText, String buttonName) {
        WebElement row = findRowByText(rowText);
        WebElement button = row.findElement(By.name(buttonName));
        click(button);
    }
}
```

## Ejemplos de Screenplay Pattern

### Tasks Compuestas

```java
public class CompleteOrderTask implements Task {
    private final Product product;
    private final PaymentInfo payment;
    
    public static CompleteOrderTask with(Product product, PaymentInfo payment) {
        return instrumented(CompleteOrderTask.class, product, payment);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            SearchProductTask.forProduct(product.getName()),
            AddProductToCartTask.product(product),
            NavigateToCartTask.open(),
            VerifyProductInCartTask.product(product),
            ProceedToCheckoutTask.proceed(),
            FillPaymentInfoTask.with(payment),
            ConfirmOrderTask.confirm()
        );
    }
}
```

### Questions Complejas

```java
public class CartSummaryQuestion implements Question<CartSummary> {
    
    public static CartSummaryQuestion current() {
        return new CartSummaryQuestion();
    }
    
    @Override
    public CartSummary answeredBy(Actor actor) {
        BrowseTheApplication ability = 
            actor.abilityTo(BrowseTheApplication.class);
        var driver = ability.getDriver();
        
        int itemCount = Integer.parseInt(
            driver.findElement(CartTargets.ITEM_COUNT.getLocator()).getText()
        );
        double total = Double.parseDouble(
            driver.findElement(CartTargets.TOTAL.getLocator()).getText()
        );
        
        return new CartSummary(itemCount, total);
    }
}
```

### Múltiples Actores

```java
public class MultiActorTest extends ScreenplayTestBase {
    
    private Actor admin;
    private Actor user;
    
    @BeforeEach
    public void setUp() {
        admin = createActor("Admin");
        user = createActor("User");
    }
    
    @Test
    public void testAdminCreatesUser() {
        // Admin crea un usuario
        admin.attemptsTo(
            LoginTask.asAdmin(),
            CreateUserTask.withDetails("newuser", "password")
        );
        
        // User se loguea
        user.attemptsTo(
            LoginTask.withCredentials("newuser", "password")
        );
        
        // Verificar que user puede acceder
        Boolean canAccess = user.asksFor(
            DashboardAccessQuestion.granted()
        );
        assertTrue(canAccess);
    }
}
```

## Integración con Múltiples Aplicaciones

### Cambiar entre Aplicaciones

```java
public class MultiAppTest extends TestBase {
    
    @Test
    public void testMultipleApps() {
        // Abrir primera aplicación
        DriverManager.getInstance().initializeDriverForApp("App1");
        App1Page app1 = new App1Page();
        app1.performAction();
        
        // Cambiar a segunda aplicación
        DriverManager.getInstance().restartDriver();
        DriverManager.getInstance().initializeDriverForApp("App2");
        App2Page app2 = new App2Page();
        app2.performAction();
    }
}
```

## Manejo de Datos de Prueba

### Usar Data Providers

```java
@ParameterizedTest
@CsvSource({
    "usuario1, password1",
    "usuario2, password2"
})
public void testLoginWithMultipleUsers(String username, String password) {
    LoginPage loginPage = new LoginPage();
    loginPage.login(username, password);
    assertTrue(loginPage.isLoggedIn());
}
```

### Cargar Datos desde Archivos

```java
public class TestDataLoader {
    
    public static List<UserData> loadUsersFromJson(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(
                new File(filePath),
                new TypeReference<List<UserData>>() {}
            );
        } catch (IOException e) {
            throw new AutomationException("Error loading test data", e);
        }
    }
}
```

## Patrones Avanzados

### Page Factory Pattern

```java
public class LoginPage extends BasePage {
    
    @FindBy(name = "username")
    private WebElement usernameField;
    
    @FindBy(name = "password")
    private WebElement passwordField;
    
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }
    
    public void login(String username, String password) {
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        passwordField.submit();
    }
}
```

### Builder Pattern para Tests

```java
public class TestBuilder {
    private String username;
    private String password;
    private boolean rememberMe;
    
    public static TestBuilder aTest() {
        return new TestBuilder();
    }
    
    public TestBuilder withUsername(String username) {
        this.username = username;
        return this;
    }
    
    public TestBuilder withPassword(String password) {
        this.password = password;
        return this;
    }
    
    public TestBuilder withRememberMe(boolean remember) {
        this.rememberMe = remember;
        return this;
    }
    
    public void execute() {
        LoginPage loginPage = new LoginPage();
        loginPage.login(username, password);
        if (rememberMe) {
            loginPage.checkRememberMe();
        }
    }
}

// Uso
TestBuilder.aTest()
    .withUsername("user")
    .withPassword("pass")
    .withRememberMe(true)
    .execute();
```

## Reporting y Screenshots

### Screenshots en Puntos Específicos

```java
public class ScreenshotTest extends TestBase {
    
    @Test
    public void testWithScreenshots() {
        takeScreenshot("01_initial_state");
        
        LoginPage loginPage = new LoginPage();
        loginPage.typeUsername("user");
        takeScreenshot("02_after_username");
        
        loginPage.typePassword("pass");
        takeScreenshot("03_after_password");
        
        loginPage.clickLogin();
        takeScreenshot("04_after_login");
    }
}
```

## Mejores Prácticas en Ejemplos

### 1. Separar Concerns

```java
// ✅ Bueno - Separar lógica de UI y negocio
public class LoginPage extends BasePage {
    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }
}

public class LoginTest extends TestBase {
    @Test
    public void testLogin() {
        loginPage.login("user", "pass");
        // Lógica de negocio en el test
        assertTrue(loginPage.isLoggedIn());
    }
}
```

### 2. Reutilizar Código

```java
// ✅ Crear métodos reutilizables
public class BasePage {
    protected void waitAndClick(By locator) {
        waitForElementToBeClickable(locator);
        click(locator);
    }
}
```

### 3. Manejo de Errores Robusto

```java
public void performActionWithRetry(By locator, int maxRetries) {
    for (int i = 0; i < maxRetries; i++) {
        try {
            click(locator);
            return;
        } catch (Exception e) {
            if (i == maxRetries - 1) {
                throw new AutomationException("Failed after retries", e);
            }
            sleep(1000);
        }
    }
}
```

## Recursos Adicionales

- [Guía de Page Object Model](PAGE_OBJECT_GUIDE.md)
- [Guía de Screenplay Pattern](SCREENPLAY_GUIDE.md)
- [Mejores Prácticas](BEST_PRACTICES.md)
