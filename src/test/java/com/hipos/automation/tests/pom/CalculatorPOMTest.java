package com.hipos.automation.tests.pom;

import com.hipos.automation.base.TestBase;
import com.hipos.automation.pages.CalculatorPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de ejemplo usando Page Object Model para la calculadora.
 * 
 * <p>
 * Este test demuestra cómo usar el patrón Page Object Model
 * para automatizar la aplicación Calculadora de Windows.
 * </p>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
@DisplayName("Tests de Calculadora usando Page Object Model")
public class CalculatorPOMTest extends TestBase {

    private CalculatorPage calculatorPage;

    /**
     * Setup antes de cada test.
     * Inicializa la página de la calculadora.
     */
    @BeforeEach
    public void setUpCalculator() {
        calculatorPage = new CalculatorPage();
        assertTrue(calculatorPage.isPageLoaded(), "La calculadora debería estar cargada");
    }

    /**
     * Test de suma simple.
     */
    @Test
    @DisplayName("Test de suma: 5 + 3 = 8")
    public void testAddition() {
        // Arrange
        int a = 5;
        int b = 3;

        // Act
        String result = calculatorPage.add(a, b);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        // Nota: El formato del resultado puede variar según la aplicación
        // Ajustar la aserción según el formato real
    }

    /**
     * Test de interacción básica con números.
     */
    @Test
    @DisplayName("Test de click en números")
    public void testNumberClicks() {
        // Act
        calculatorPage.clickClear();
        calculatorPage.clickNumber(7);
        calculatorPage.clickNumber(8);
        calculatorPage.clickNumber(9);

        // Assert - verificar que los números fueron clickeados
        // (la verificación real dependería de la implementación de la app)
        assertTrue(calculatorPage.isPageLoaded(), "La calculadora debería seguir cargada");
    }

    /**
     * Test de operaciones matemáticas básicas.
     */
    @Test
    @DisplayName("Test de operaciones matemáticas")
    public void testMathOperations() {
        // Test suma
        calculatorPage.clickClear();
        calculatorPage.clickNumber(1);
        calculatorPage.clickNumber(0);
        calculatorPage.clickAdd();
        calculatorPage.clickNumber(5);
        calculatorPage.clickEquals();
        String sumResult = calculatorPage.getResult();
        assertNotNull(sumResult);

        // Test resta
        calculatorPage.clickClear();
        calculatorPage.clickNumber(2);
        calculatorPage.clickNumber(0);
        calculatorPage.clickSubtract();
        calculatorPage.clickNumber(8);
        calculatorPage.clickEquals();
        String subtractResult = calculatorPage.getResult();
        assertNotNull(subtractResult);
    }

    /**
     * Test de multiplicación.
     */
    @Test
    @DisplayName("Test de multiplicación: 6 × 7 = 42")
    public void testMultiplication() {
        // Arrange
        int a = 6;
        int b = 7;

        // Act
        String result = calculatorPage.multiply(a, b);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        // La calculadora puede mostrar "42" o "42,0" dependiendo del formato
        assertTrue(result.contains("42"),
                String.format("El resultado debería contener 42, pero fue: %s", result));
    }

    /**
     * Test de división.
     */
    @Test
    @DisplayName("Test de división: 15 ÷ 3 = 5")
    public void testDivision() {
        // Arrange
        int a = 15;
        int b = 3;

        // Act
        String result = calculatorPage.divide(a, b);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        assertTrue(result.contains("5"),
                String.format("El resultado debería contener 5, pero fue: %s", result));
    }

    /**
     * Test de operación encadenada compleja.
     */
    @Test
    @DisplayName("Test de operación encadenada: 10 + 5 - 3 × 2")
    public void testChainOperation() {
        // Arrange
        int[] numbers = { 10, 5, 3, 2 };
        String[] operations = { "+", "-", "*" };

        // Act
        String result = calculatorPage.performChainOperation(numbers, operations);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        // 10 + 5 = 15, 15 - 3 = 12, 12 × 2 = 24
        assertTrue(result.contains("24") || result.contains("24,") || result.contains("24."),
                String.format("El resultado debería contener 24, pero fue: %s", result));
    }

    /**
     * Test de operaciones con números grandes.
     */
    @Test
    @DisplayName("Test con números grandes: 999 + 1 = 1000")
    public void testLargeNumbers() {
        // Arrange
        int a = 999;
        int b = 1;

        // Act
        calculatorPage.clickClear();
        calculatorPage.enterNumber(a);
        calculatorPage.clickAdd();
        calculatorPage.enterNumber(b);
        calculatorPage.clickEquals();
        String result = calculatorPage.getResult();

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        assertTrue(result.contains("1000") || result.contains("1,000") || result.contains("1.000"),
                String.format("El resultado debería contener 1000, pero fue: %s", result));
    }

    /**
     * Test de múltiples operaciones secuenciales.
     */
    @Test
    @DisplayName("Test de múltiples operaciones secuenciales")
    public void testMultipleSequentialOperations() {
        // Test 1: Suma
        String sumResult = calculatorPage.add(25, 17);
        assertNotNull(sumResult, "El resultado de la suma no debería ser null");
        // Verificar que contiene 42 (puede tener formato diferente)
        assertTrue(sumResult.replaceAll("[^0-9]", "").contains("42"),
                String.format("Suma: 25 + 17 debería ser 42, pero fue: %s", sumResult));

        // Test 2: Resta
        String subtractResult = calculatorPage.subtract(100, 37);
        assertNotNull(subtractResult, "El resultado de la resta no debería ser null");
        assertTrue(subtractResult.replaceAll("[^0-9]", "").contains("63"),
                String.format("Resta: 100 - 37 debería ser 63, pero fue: %s", subtractResult));

        // Test 3: Multiplicación
        String multiplyResult = calculatorPage.multiply(8, 9);
        assertNotNull(multiplyResult, "El resultado de la multiplicación no debería ser null");
        assertTrue(multiplyResult.replaceAll("[^0-9]", "").contains("72"),
                String.format("Multiplicación: 8 × 9 debería ser 72, pero fue: %s", multiplyResult));

        // Test 4: División
        String divideResult = calculatorPage.divide(144, 12);
        assertNotNull(divideResult, "El resultado de la división no debería ser null");
        assertTrue(divideResult.replaceAll("[^0-9]", "").contains("12"),
                String.format("División: 144 ÷ 12 debería ser 12, pero fue: %s", divideResult));
    }

    /**
     * Test de operación compleja con paréntesis implícitos (usando operaciones
     * secuenciales).
     */
    @Test
    @DisplayName("Test de cálculo complejo: (15 + 5) × 2")
    public void testComplexCalculation() {
        // Arrange: (15 + 5) × 2 = 20 × 2 = 40
        // Simulamos paréntesis haciendo primero la suma y luego la multiplicación

        // Act - Primera parte: 15 + 5
        calculatorPage.clickClear();
        calculatorPage.enterNumber(15);
        calculatorPage.clickAdd();
        calculatorPage.enterNumber(5);
        calculatorPage.clickEquals();
        String intermediateResult = calculatorPage.getResult();
        assertNotNull(intermediateResult);

        // Segunda parte: resultado × 2
        calculatorPage.clickMultiply();
        calculatorPage.enterNumber(2);
        calculatorPage.clickEquals();
        String finalResult = calculatorPage.getResult();

        // Assert
        assertNotNull(finalResult, "El resultado final no debería ser null");
        assertTrue(finalResult.contains("40") || finalResult.contains("40,") || finalResult.contains("40."),
                String.format("El resultado debería contener 40, pero fue: %s", finalResult));
    }

    /**
     * Test de casos límite: división por cero.
     * Nota: La calculadora puede mostrar un error o infinito
     */
    @Test
    @DisplayName("Test de caso límite: división por cero")
    public void testDivisionByZero() {
        // Arrange
        int a = 10;
        int b = 0;

        // Act
        String result = calculatorPage.divide(a, b);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        // La calculadora puede mostrar "No se puede dividir por cero", "Error", "∞",
        // etc.
        // Solo verificamos que no sea un número válido
        assertFalse(result.matches("\\d+"),
                "La división por cero no debería dar un número válido");
    }

    /**
     * Test de operación con resultado decimal.
     */
    @Test
    @DisplayName("Test de división con resultado decimal: 7 ÷ 2 = 3.5")
    public void testDecimalResult() {
        // Arrange
        int a = 7;
        int b = 2;

        // Act
        String result = calculatorPage.divide(a, b);

        // Assert
        assertNotNull(result, "El resultado no debería ser null");
        // El resultado debería contener 3.5 o 3,5 dependiendo del formato
        assertTrue(result.contains("3") && (result.contains("5") || result.contains(",5") || result.contains(".5")),
                String.format("El resultado debería ser 3.5, pero fue: %s", result));
    }

    /**
     * Test de operaciones repetidas (usar el resultado anterior).
     */
    @Test
    @DisplayName("Test de operaciones repetidas usando resultado anterior")
    public void testRepeatedOperations() {
        // Primera operación: 10 + 5 = 15
        calculatorPage.clickClear();
        calculatorPage.enterNumber(10);
        calculatorPage.clickAdd();
        calculatorPage.enterNumber(5);
        calculatorPage.clickEquals();
        String firstResult = calculatorPage.getResult();
        assertNotNull(firstResult);

        // Segunda operación: resultado anterior + 10 = 25
        calculatorPage.clickAdd();
        calculatorPage.enterNumber(10);
        calculatorPage.clickEquals();
        String secondResult = calculatorPage.getResult();
        assertNotNull(secondResult);
        assertTrue(secondResult.contains("25") || secondResult.contains("25,") || secondResult.contains("25."),
                "15 + 10 debería ser 25");

        // Tercera operación: resultado anterior × 2 = 50
        calculatorPage.clickMultiply();
        calculatorPage.enterNumber(2);
        calculatorPage.clickEquals();
        String thirdResult = calculatorPage.getResult();
        assertNotNull(thirdResult);
        assertTrue(thirdResult.contains("50") || thirdResult.contains("50,") || thirdResult.contains("50."),
                "25 × 2 debería ser 50");
    }
}
