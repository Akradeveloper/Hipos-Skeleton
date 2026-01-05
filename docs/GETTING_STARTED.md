# Guía de Inicio Rápido

Esta guía te ayudará a configurar y comenzar a usar el proyecto de automatización de Windows.

## Requisitos del Sistema

- **Sistema Operativo**: Windows 10 o superior
- **Java**: JDK 11 o superior
- **Maven**: 3.6 o superior
- **IDE**: IntelliJ IDEA, Eclipse, VS Code, o cualquier IDE compatible con Java

## Paso 1: Instalar WinAppDriver

1. **Descargar WinAppDriver**
   - Visita: https://github.com/Microsoft/WinAppDriver/releases
   - Descarga la última versión estable

2. **Instalar WinAppDriver**
   - Ejecuta el instalador descargado
   - Sigue las instrucciones del instalador
   - Acepta los términos y condiciones

3. **Iniciar WinAppDriver**
   - Opción 1: Iniciar manualmente desde el menú de inicio
   - Opción 2: Ejecutar desde la línea de comandos:
     ```bash
     "C:\Program Files\Windows Application Driver\WinAppDriver.exe"
     ```

4. **Verificar que WinAppDriver está corriendo**
   - Abre un navegador y visita: http://127.0.0.1:4723
   - Deberías ver una respuesta JSON del servidor

## Paso 2: Configurar el Proyecto

1. **Clonar o descargar el proyecto**

```bash
git clone <repository-url>
cd Hipos-Skeleton
```

2. **Compilar el proyecto**

```bash
mvn clean install
```

3. **Configurar las propiedades**

Edita `src/main/resources/config/appium.properties`:

```properties
appium.server.url=http://127.0.0.1:4723
appium.platform.name=Windows
```

## Paso 3: Tu Primer Test con Page Object Model

1. **Crear un Page Object**

Crea `src/test/java/com/hipos/automation/pages/MyAppPage.java`:

```java
package com.hipos.automation.pages;

import com.hipos.automation.pages.BasePage;
import org.openqa.selenium.By;

public class MyAppPage extends BasePage {
    
    private By buttonExample = By.name("ButtonName");
    
    @Override
    public boolean isPageLoaded() {
        return isElementVisible(buttonExample);
    }
    
    public void clickButton() {
        click(buttonExample);
    }
}
```

2. **Crear un Test**

Crea `src/test/java/com/hipos/automation/tests/pom/MyAppTest.java`:

```java
package com.hipos.automation.tests.pom;

import com.hipos.automation.base.TestBase;
import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.pages.MyAppPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyAppTest extends TestBase {
    
    private MyAppPage myAppPage;
    
    @BeforeEach
    public void setUp() {
        // Inicializar driver para una aplicación específica
        DriverManager.getInstance().initializeDriverForApp("YourAppId");
        myAppPage = new MyAppPage();
    }
    
    @Test
    public void testMyApp() {
        assertTrue(myAppPage.isPageLoaded());
        myAppPage.clickButton();
    }
}
```

3. **Ejecutar el test**

```bash
mvn test -Dtest=MyAppTest
```

## Paso 4: Tu Primer Test con Screenplay Pattern

1. **Crear Targets**

Crea `src/test/java/com/hipos/automation/screenplay/targets/MyAppTargets.java`:

```java
package com.hipos.automation.screenplay.targets;

import com.hipos.automation.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MyAppTargets {
    public static final Target BUTTON_EXAMPLE = 
        Target.the("botón de ejemplo").located(By.name("ButtonName"));
}
```

2. **Crear un Test**

Crea `src/test/java/com/hipos/automation/tests/screenplay/MyAppScreenplayTest.java`:

```java
package com.hipos.automation.tests.screenplay;

import com.hipos.automation.base.ScreenplayTestBase;
import com.hipos.automation.driver.DriverManager;
import com.hipos.automation.screenplay.interactions.Click;
import net.serenitybdd.screenplay.Actor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.hipos.automation.screenplay.targets.MyAppTargets.BUTTON_EXAMPLE;

public class MyAppScreenplayTest extends ScreenplayTestBase {
    
    private Actor usuario;
    
    @BeforeEach
    public void setUp() {
        DriverManager.getInstance().initializeDriverForApp("YourAppId");
        usuario = createActor("Usuario");
    }
    
    @Test
    public void testMyApp() {
        usuario.attemptsTo(Click.on(BUTTON_EXAMPLE));
    }
}
```

3. **Ejecutar el test**

```bash
mvn test -Dtest=MyAppScreenplayTest
```

## Paso 5: Verificación de Instalación

Ejecuta los tests de ejemplo incluidos:

```bash
# Test con POM
mvn test -Dtest=CalculatorPOMTest

# Test con Screenplay
mvn test -Dtest=CalculatorScreenplayTest
```

Si los tests se ejecutan correctamente, ¡tu instalación está completa!

## Próximos Pasos

- Lee la [Guía de Page Object Model](PAGE_OBJECT_GUIDE.md)
- Lee la [Guía de Screenplay Pattern](SCREENPLAY_GUIDE.md)
- Revisa los [Ejemplos Avanzados](EXAMPLES.md)
- Consulta las [Mejores Prácticas](BEST_PRACTICES.md)

## Solución de Problemas

Si encuentras problemas:

1. Verifica que WinAppDriver esté corriendo
2. Verifica la configuración en `appium.properties`
3. Revisa los logs en `logs/automation.log`
4. Consulta [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

## Recursos Adicionales

- [Documentación de WinAppDriver](https://github.com/Microsoft/WinAppDriver)
- [Documentación de Appium](https://appium.io/docs/en/about-appium/intro/)
- [Documentación de Serenity BDD](https://serenity-bdd.github.io/docs/)
