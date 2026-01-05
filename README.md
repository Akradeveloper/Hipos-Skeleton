# Hipos Skeleton - Windows Desktop Automation

Proyecto base configurable para automatización de aplicaciones de escritorio Windows usando **WinAppDriver**, **Appium** y **Java**. Soporta dos patrones de diseño: **Page Object Model** y **Screenplay Pattern**, permitiendo elegir el más adecuado según las necesidades del proyecto.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Requisitos Previos](#requisitos-previos)
- [Instalación](#instalación)
- [Quick Start](#quick-start)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Patrones de Diseño](#patrones-de-diseño)
- [Documentación](#documentación)
- [Ejemplos](#ejemplos)
- [Configuración](#configuración)
- [Contribuir](#contribuir)
- [Licencia](#licencia)

## ✨ Características

- ✅ **Configuración flexible** mediante archivos properties
- ✅ **Soporte para múltiples aplicaciones** desde configuración
- ✅ **Dos patrones de diseño disponibles:**
  - **Page Object Model**: Clásico, fácil de entender, ideal para equipos pequeños
  - **Screenplay Pattern**: Moderno, escalable, ideal para proyectos grandes y complejos
- ✅ **Manejo robusto de esperas y errores**
- ✅ **Logging detallado** con Log4j2
- ✅ **Screenshots automáticos** en fallos
- ✅ **Ejemplos completos** para ambos patrones
- ✅ **Documentación exhaustiva** con guías paso a paso

## 🔧 Requisitos Previos

- **Java 11** o superior
- **Maven 3.6+**
- **Windows 10** o superior
- **WinAppDriver** instalado y configurado
- **IDE** (IntelliJ IDEA, Eclipse, VS Code, etc.)

### Instalación de WinAppDriver

1. Descargar WinAppDriver desde: https://github.com/Microsoft/WinAppDriver/releases
2. Instalar el ejecutable
3. Ejecutar WinAppDriver (puede iniciarse automáticamente o manualmente)
4. Verificar que esté corriendo en `http://127.0.0.1:4723`

## 🚀 Instalación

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

Editar `src/main/resources/config/appium.properties` y `application.properties` según tus necesidades.

## 📖 Quick Start

### Page Object Model

```java
public class LoginTest extends TestBase {
    @Test
    public void testLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.typeUsername("usuario");
        loginPage.typePassword("password");
        loginPage.clickLogin();
        assertTrue(loginPage.isLoggedIn());
    }
}
```

### Screenplay Pattern

```java
public class LoginScreenplayTest extends ScreenplayTestBase {
    private Actor usuario;
    
    @BeforeEach
    public void setUpActor() {
        usuario = createActor("Usuario");
    }
    
    @Test
    public void testLogin() {
        usuario.attemptsTo(
            Type.theValue("usuario").into(USERNAME_FIELD),
            Type.theValue("password").into(PASSWORD_FIELD),
            Click.on(LOGIN_BUTTON)
        );
        
        String welcomeMessage = usuario.asksFor(WelcomeMessageQuestion.displayed());
        assertNotNull(welcomeMessage);
    }
}
```

## 📁 Estructura del Proyecto

```
Hipos-Skeleton/
├── src/
│   ├── main/
│   │   ├── java/com/hipos/automation/
│   │   │   ├── config/          # Gestión de configuración
│   │   │   ├── driver/          # Gestión de drivers
│   │   │   ├── pages/           # Page Object Model
│   │   │   ├── screenplay/      # Screenplay Pattern
│   │   │   ├── utils/           # Utilidades
│   │   │   └── exceptions/      # Excepciones personalizadas
│   │   └── resources/
│   │       └── config/           # Archivos de configuración
│   └── test/
│       ├── java/com/hipos/automation/
│       │   ├── base/            # Clases base para tests
│       │   ├── pages/           # Ejemplos POM
│       │   ├── screenplay/      # Ejemplos Screenplay
│       │   └── tests/           # Tests de ejemplo
│       └── resources/
└── docs/                        # Documentación detallada
```

## 🎭 Patrones de Diseño

### Page Object Model (POM)

**Ventajas:**
- Fácil de entender y aprender
- Ideal para equipos pequeños
- Rápido de implementar
- Ampliamente conocido

**Cuándo usarlo:**
- Proyectos pequeños o medianos
- Equipos con poca experiencia en automatización
- Cuando se necesita implementar rápidamente

**Ejemplo:**
```java
public class LoginPage extends BasePage {
    private By usernameField = By.name("username");
    
    public void login(String username, String password) {
        typeText(usernameField, username);
        typeText(passwordField, password);
        click(loginButton);
    }
}
```

### Screenplay Pattern

**Ventajas:**
- Altamente escalable
- Código más legible y expresivo
- Mejor separación de responsabilidades
- Fácil de mantener y extender

**Cuándo usarlo:**
- Proyectos grandes y complejos
- Equipos experimentados
- Cuando se necesita alta mantenibilidad
- Proyectos de larga duración

**Ejemplo:**
```java
Actor usuario = createActor("Usuario");
usuario.attemptsTo(
    LoginTask.withCredentials("usuario", "password")
);
String welcomeText = usuario.asksFor(WelcomeMessageQuestion.displayed());
```

## 📚 Documentación

La documentación completa está disponible en la carpeta `docs/`:

- **[GETTING_STARTED.md](docs/GETTING_STARTED.md)** - Guía de inicio rápido
- **[PAGE_OBJECT_GUIDE.md](docs/PAGE_OBJECT_GUIDE.md)** - Guía completa de Page Object Model
- **[SCREENPLAY_GUIDE.md](docs/SCREENPLAY_GUIDE.md)** - Guía completa de Screenplay Pattern
- **[CONFIGURATION.md](docs/CONFIGURATION.md)** - Guía de configuración detallada
- **[BEST_PRACTICES.md](docs/BEST_PRACTICES.md)** - Mejores prácticas y recomendaciones
- **[TROUBLESHOOTING.md](docs/TROUBLESHOOTING.md)** - Solución de problemas comunes
- **[API_REFERENCE.md](docs/API_REFERENCE.md)** - Referencia de API (JavaDoc)
- **[EXAMPLES.md](docs/EXAMPLES.md)** - Ejemplos avanzados

## 💡 Ejemplos

El proyecto incluye ejemplos completos para ambos patrones:

- **POM Examples**: `src/test/java/com/hipos/automation/tests/pom/`
- **Screenplay Examples**: `src/test/java/com/hipos/automation/tests/screenplay/`

## ⚙️ Configuración

### Archivos de Configuración

- `src/main/resources/config/application.properties` - Configuración general
- `src/main/resources/config/appium.properties` - Configuración de Appium

### Propiedades Principales

```properties
# Appium
appium.server.url=http://127.0.0.1:4723
appium.platform.name=Windows
appium.implicit.wait=5000

# Application
default.timeout=30
screenshot.on.failure=true
```

Ver [CONFIGURATION.md](docs/CONFIGURATION.md) para más detalles.

## 🧪 Ejecutar Tests

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar tests específicos
mvn test -Dtest=CalculatorPOMTest

# Ejecutar con logging detallado
mvn test -X
```

## 📝 Generar JavaDoc

```bash
mvn javadoc:javadoc
```

La documentación se generará en `target/site/apidocs/`

## 🤝 Contribuir

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 👥 Autores

- **Hipos Automation Team**

## 🙏 Agradecimientos

- Microsoft WinAppDriver
- Appium Community
- Serenity BDD
- Selenium WebDriver

---

**¿Necesitas ayuda?** Consulta la [documentación](docs/) o abre un issue en el repositorio.
