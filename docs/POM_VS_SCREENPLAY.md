# POM vs Screenplay Pattern: Guía Comparativa

Este documento explica las diferencias, ventajas y desventajas de usar **Page Object Model (POM)** versus **Screenplay Pattern** para automatización de pruebas.

## Tabla de Contenidos

1. [Introducción](#introducción)
2. [Page Object Model (POM)](#page-object-model-pom)
3. [Screenplay Pattern](#screenplay-pattern)
4. [Comparación Detallada](#comparación-detallada)
5. [Cuándo Usar Cada Patrón](#cuándo-usar-cada-patrón)
6. [Ejemplos Comparativos](#ejemplos-comparativos)
7. [Recomendaciones](#recomendaciones)

---

## Introducción

Tanto **Page Object Model (POM)** como **Screenplay Pattern** son patrones de diseño utilizados en automatización de pruebas para mejorar la mantenibilidad, reutilización y legibilidad del código de pruebas. Cada uno tiene su filosofía y enfoque particular.

### Page Object Model (POM)

POM es un patrón que encapsula la lógica de interacción con elementos de la interfaz de usuario en clases llamadas "Page Objects". Cada página o pantalla de la aplicación tiene su propia clase que contiene los localizadores y métodos para interactuar con los elementos.

### Screenplay Pattern

Screenplay Pattern es un patrón más moderno y orientado a comportamientos que modela las pruebas como una obra de teatro, donde los **Actores** realizan **Tareas** (Tasks) usando sus **Habilidades** (Abilities) y hacen **Preguntas** (Questions) para verificar el estado del sistema.

---

## Page Object Model (POM)

### Conceptos Clave

- **Page Objects**: Clases que representan páginas/pantallas de la aplicación
- **Localizadores**: Encapsulados en las clases Page Object
- **Métodos de acción**: Métodos que realizan acciones en los elementos
- **Tests**: Usan directamente los Page Objects para interactuar

### Estructura Típica

```
src/
├── main/java/
│   └── pages/
│       └── BasePage.java          # Clase base con métodos comunes
│       └── CalculatorPage.java    # Page Object específico
└── test/java/
    └── tests/pom/
        └── CalculatorPOMTest.java # Tests que usan Page Objects
```

### Ejemplo de Código

```java
// Page Object
public class CalculatorPage extends BasePage {
    private final By button5 = By.xpath("//Button[@Name='5']");
    private final By buttonAdd = By.xpath("//Button[@Name='+']");
    private final By resultDisplay = By.xpath("//Text[@AutomationId='CalculatorResults']");
    
    public void clickNumber(int number) {
        click(getNumberButton(number));
    }
    
    public String add(int a, int b) {
        clickClear();
        enterNumber(a);
        clickAdd();
        enterNumber(b);
        clickEquals();
        return getResult();
    }
}

// Test
@Test
public void testAddition() {
    CalculatorPage calculator = new CalculatorPage();
    String result = calculator.add(5, 3);
    assertNotNull(result);
}
```

### Ventajas de POM

✅ **Simplicidad**: Fácil de entender y aprender, especialmente para desarrolladores con experiencia en OOP

✅ **Familiaridad**: Patrón ampliamente conocido y usado en la industria

✅ **Encapsulación**: Los localizadores y la lógica de interacción están encapsulados en un solo lugar

✅ **Mantenibilidad**: Si cambia un elemento de la UI, solo necesitas actualizar el Page Object

✅ **Reutilización**: Los métodos del Page Object pueden ser reutilizados en múltiples tests

✅ **Separación de responsabilidades**: Los tests se enfocan en la lógica de negocio, no en detalles técnicos

✅ **Bajo acoplamiento**: Los tests no dependen directamente de los localizadores

✅ **IDE-friendly**: Fácil navegación y autocompletado en IDEs modernos

### Desventajas de POM

❌ **Acoplamiento con la UI**: Los Page Objects están fuertemente acoplados a la estructura de la interfaz

❌ **God Objects**: Los Page Objects pueden volverse muy grandes si una página tiene muchos elementos

❌ **Dificultad para flujos complejos**: Manejar flujos que cruzan múltiples páginas puede ser complicado

❌ **Falta de expresividad**: Los tests pueden no ser tan legibles como en Screenplay

❌ **Métodos genéricos**: A veces se crean métodos muy genéricos que no expresan bien la intención

❌ **Duplicación de código**: Puede haber duplicación entre Page Objects similares

---

## Screenplay Pattern

### Conceptos Clave

- **Actor**: Representa al usuario que realiza las acciones
- **Task**: Representa una tarea que el actor puede realizar
- **Question**: Representa una pregunta que el actor puede hacer sobre el estado del sistema
- **Ability**: Representa una habilidad que el actor tiene (ej: navegar la aplicación)
- **Target**: Representa un elemento de la UI de forma descriptiva

### Estructura Típica

```
src/
├── main/java/
│   └── screenplay/
│       ├── abilities/
│       │   └── BrowseTheApplication.java
│       ├── interactions/
│       │   └── Click.java
│       │   └── Type.java
│       └── targets/
│           └── Target.java
└── test/java/
    ├── screenplay/
    │   ├── tasks/
    │   │   └── CalculateTask.java
    │   ├── questions/
    │   │   └── ElementTextQuestion.java
    │   └── targets/
    │       └── CalculatorTargets.java
    └── tests/screenplay/
        └── CalculatorScreenplayTest.java
```

### Ejemplo de Código

```java
// Task
public class CalculateTask implements Task {
    private final int firstNumber;
    private final int secondNumber;
    
    public static CalculateTask add(int a, int b) {
        return new CalculateTask(a, b, "add");
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Click.on(BUTTON_CLEAR),
            Click.on(getNumberButton(firstNumber)),
            Click.on(BUTTON_ADD),
            Click.on(getNumberButton(secondNumber)),
            Click.on(BUTTON_EQUALS)
        );
    }
}

// Test
@Test
public void testAddition() {
    Actor usuario = createActor("Usuario");
    usuario.attemptsTo(CalculateTask.add(5, 3));
    
    String result = usuario.asksFor(
        ElementTextQuestion.of(RESULT_DISPLAY)
    );
    assertNotNull(result);
}
```

### Ventajas de Screenplay

✅ **Expresividad**: Los tests leen como historias de usuario, son muy legibles

✅ **Composición**: Las Tasks pueden componerse fácilmente para crear flujos complejos

✅ **Separación clara**: Separación clara entre qué hacer (Tasks) y cómo hacerlo (Interactions)

✅ **Reutilización**: Las Tasks y Questions son altamente reutilizables

✅ **Testabilidad**: Fácil de testear las Tasks y Questions de forma aislada

✅ **Escalabilidad**: Fácil agregar nuevas Tasks y Questions sin modificar código existente

✅ **Orientado a comportamientos**: Se enfoca en el comportamiento del usuario, no en la estructura de la UI

✅ **Flexibilidad**: Permite diferentes implementaciones de las mismas Tasks

✅ **Legibilidad**: Los tests son auto-documentados y fáciles de entender para no-programadores

### Desventajas de Screenplay

❌ **Curva de aprendizaje**: Requiere más tiempo para entender los conceptos y la estructura

❌ **Complejidad inicial**: Más archivos y estructura que POM

❌ **Overhead**: Puede ser excesivo para proyectos pequeños o simples

❌ **Menos familiar**: No es tan conocido como POM en la industria

❌ **Abstracción adicional**: Capa adicional de abstracción puede hacer debugging más difícil

❌ **Dependencias**: Requiere bibliotecas adicionales (como Serenity BDD)

❌ **Rigidez**: La estructura puede ser rígida para casos muy simples

---

## Comparación Detallada

### Tabla Comparativa

| Aspecto | Page Object Model | Screenplay Pattern |
|---------|------------------|-------------------|
| **Curva de aprendizaje** | Baja | Media-Alta |
| **Complejidad del código** | Media | Alta |
| **Legibilidad de tests** | Buena | Excelente |
| **Mantenibilidad** | Buena | Excelente |
| **Reutilización** | Buena | Excelente |
| **Expresividad** | Media | Alta |
| **Familiaridad en la industria** | Alta | Media |
| **Tamaño del proyecto** | Cualquiera | Mejor para proyectos grandes |
| **Flexibilidad** | Media | Alta |
| **Composición de acciones** | Limitada | Excelente |
| **Separación de responsabilidades** | Buena | Excelente |
| **Testing de componentes** | Media | Alta |

### Comparación de Código

#### Mismo Test en POM

```java
@Test
public void testComplexCalculation() {
    CalculatorPage calculator = new CalculatorPage();
    
    // Primera operación: 15 + 5
    calculator.clickClear();
    calculator.enterNumber(15);
    calculator.clickAdd();
    calculator.enterNumber(5);
    calculator.clickEquals();
    
    // Segunda operación: resultado × 2
    calculator.clickMultiply();
    calculator.enterNumber(2);
    calculator.clickEquals();
    
    String result = calculator.getResult();
    assertTrue(result.contains("40"));
}
```

#### Mismo Test en Screenplay

```java
@Test
public void testComplexCalculation() {
    Actor usuario = createActor("Usuario");
    
    usuario.attemptsTo(
        CalculateTask.add(15, 5),
        Click.on(BUTTON_MULTIPLY),
        Click.on(BUTTON_2),
        Click.on(BUTTON_EQUALS)
    );
    
    String result = usuario.asksFor(
        ElementTextQuestion.of(RESULT_DISPLAY)
    );
    assertTrue(result.contains("40"));
}
```

**Observaciones**:
- **POM**: Más verboso, pero más explícito sobre cada paso
- **Screenplay**: Más conciso y legible, lee como una historia

---

## Cuándo Usar Cada Patrón

### Usa Page Object Model (POM) cuando:

✅ **Proyectos pequeños o medianos**: Para proyectos con pocas páginas/pantallas

✅ **Equipos nuevos en automatización**: Si el equipo no tiene experiencia previa con patrones avanzados

✅ **Aplicaciones simples**: Cuando la aplicación tiene flujos relativamente simples

✅ **Mantenimiento rápido**: Cuando necesitas resultados rápidos y el código no necesita escalar mucho

✅ **Familiaridad del equipo**: Si el equipo ya conoce y prefiere POM

✅ **Presupuesto limitado**: Cuando hay restricciones de tiempo o recursos

### Usa Screenplay Pattern cuando:

✅ **Proyectos grandes**: Para proyectos con muchas páginas y flujos complejos

✅ **Equipos experimentados**: Cuando el equipo tiene experiencia con patrones de diseño avanzados

✅ **Aplicaciones complejas**: Para aplicaciones con flujos complejos que cruzan múltiples pantallas

✅ **Largo plazo**: Cuando el proyecto se mantendrá por mucho tiempo

✅ **Colaboración con no-programadores**: Cuando los tests deben ser legibles para analistas de negocio

✅ **Alta reutilización**: Cuando necesitas reutilizar Tasks y Questions en múltiples contextos

✅ **BDD/TDD**: Cuando trabajas con metodologías BDD o TDD

---

## Ejemplos Comparativos

### Ejemplo 1: Operación Simple

#### POM
```java
@Test
public void testSimpleAddition() {
    CalculatorPage calculator = new CalculatorPage();
    String result = calculator.add(5, 3);
    assertNotNull(result);
}
```

#### Screenplay
```java
@Test
public void testSimpleAddition() {
    Actor usuario = createActor("Usuario");
    usuario.attemptsTo(CalculateTask.add(5, 3));
    
    Boolean isVisible = usuario.asksFor(
        ElementVisibilityQuestion.of(RESULT_DISPLAY)
    );
    assertTrue(isVisible);
}
```

**Análisis**: POM es más directo para casos simples, Screenplay es más verboso pero más expresivo.

### Ejemplo 2: Flujo Complejo

#### POM
```java
@Test
public void testComplexFlow() {
    LoginPage loginPage = new LoginPage();
    loginPage.login("user", "pass");
    
    DashboardPage dashboard = new DashboardPage();
    dashboard.navigateToSettings();
    
    SettingsPage settings = new SettingsPage();
    settings.updateProfile("newName");
    settings.save();
    
    assertTrue(settings.isSuccessMessageVisible());
}
```

#### Screenplay
```java
@Test
public void testComplexFlow() {
    Actor usuario = createActor("Usuario");
    
    usuario.attemptsTo(
        LoginTask.withCredentials("user", "pass"),
        NavigateToSettingsTask.as(usuario),
        UpdateProfileTask.withName("newName"),
        SaveSettingsTask.as(usuario)
    );
    
    Boolean isSuccess = usuario.asksFor(
        SuccessMessageVisibilityQuestion.isVisible()
    );
    assertTrue(isSuccess);
}
```

**Análisis**: Screenplay es más legible y composable para flujos complejos.

### Ejemplo 3: Reutilización

#### POM
```java
// En múltiples tests
CalculatorPage calculator = new CalculatorPage();
calculator.add(10, 5);
calculator.multiply(2);
// ... repetido en varios lugares
```

#### Screenplay
```java
// Task reutilizable
public class PerformCalculationTask implements Task {
    public static PerformCalculationTask addThenMultiply(int a, int b, int multiplier) {
        return new PerformCalculationTask(a, b, multiplier);
    }
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            CalculateTask.add(a, b),
            Click.on(getMultiplierButton(multiplier)),
            Click.on(BUTTON_EQUALS)
        );
    }
}

// Uso en tests
usuario.attemptsTo(PerformCalculationTask.addThenMultiply(10, 5, 2));
```

**Análisis**: Screenplay facilita más la composición y reutilización de flujos.

---

## Recomendaciones

### Para Proyectos Nuevos

1. **Empieza con POM** si:
   - El equipo es nuevo en automatización
   - El proyecto es pequeño o mediano
   - Necesitas resultados rápidos

2. **Considera Screenplay** si:
   - El proyecto será grande y complejo
   - El equipo tiene experiencia
   - Priorizas legibilidad y mantenibilidad a largo plazo

### Para Proyectos Existentes

1. **Mantén POM** si:
   - Ya tienes una base sólida de Page Objects
   - El equipo está cómodo con POM
   - La migración sería costosa

2. **Migra a Screenplay** si:
   - Tienes problemas de mantenibilidad
   - Los tests son difíciles de leer
   - Necesitas mejor composición de acciones

### Mejores Prácticas Híbridas

Puedes combinar ambos patrones:

```java
// Usar POM para encapsular elementos
public class CalculatorPage extends BasePage {
    // Localizadores y métodos básicos
}

// Usar Screenplay para flujos complejos
public class ComplexCalculationTask implements Task {
    private final CalculatorPage calculator;
    
    @Override
    public <T extends Actor> void performAs(T actor) {
        // Usar métodos del Page Object dentro de la Task
        calculator.add(10, 5);
        calculator.multiply(2);
    }
}
```

---

## Conclusión

Ambos patrones son válidos y tienen su lugar en automatización de pruebas:

- **POM** es más simple, familiar y adecuado para proyectos pequeños/medianos
- **Screenplay** es más expresivo, escalable y adecuado para proyectos grandes/complejos

La elección depende de:
- Tamaño y complejidad del proyecto
- Experiencia del equipo
- Requisitos de mantenibilidad a largo plazo
- Preferencias del equipo

**Recomendación final**: Si estás empezando, comienza con POM. Si el proyecto crece y necesitas mejor legibilidad y composición, considera migrar a Screenplay o usar un enfoque híbrido.

---

## Referencias

- [Page Object Model Guide](PAGE_OBJECT_GUIDE.md)
- [Screenplay Pattern Guide](SCREENPLAY_GUIDE.md)
- [Best Practices](BEST_PRACTICES.md)
- [Examples](EXAMPLES.md)

---

**Última actualización**: Enero 2026
**Versión**: 1.0.0

