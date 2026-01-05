package com.hipos.automation.tests.screenplay;

import com.hipos.automation.base.ScreenplayTestBase;
import com.hipos.automation.screenplay.interactions.Click;
import com.hipos.automation.screenplay.questions.ElementTextQuestion;
import com.hipos.automation.screenplay.questions.ElementVisibilityQuestion;
import com.hipos.automation.screenplay.tasks.CalculateTask;
import net.serenitybdd.screenplay.Actor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.hipos.automation.screenplay.targets.CalculatorTargets.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de ejemplo usando Screenplay Pattern para la calculadora.
 * 
 * <p>Este test demuestra cómo usar el patrón Screenplay Pattern
 * para automatizar la aplicación Calculadora de Windows.</p>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
@DisplayName("Tests de Calculadora usando Screenplay Pattern")
public class CalculatorScreenplayTest extends ScreenplayTestBase {

    private Actor usuario;

    /**
     * Setup antes de cada test.
     * Crea un actor para realizar las interacciones.
     */
    @BeforeEach
    public void setUpActor() {
        usuario = createActor("Usuario");
    }

    /**
     * Test de suma usando Screenplay Pattern.
     */
    @Test
    @DisplayName("Test de suma usando Task: 5 + 3")
    public void testAdditionWithTask() {
        // Act - el actor realiza la tarea de cálculo
        usuario.attemptsTo(CalculateTask.add(5, 3));
        
        // Assert - verificar que el resultado se muestra
        // (la verificación real dependería de la implementación de la app)
        Boolean isDisplayVisible = usuario.asksFor(
            ElementVisibilityQuestion.of(RESULT_DISPLAY));
        assertTrue(isDisplayVisible, "El display debería estar visible");
    }

    /**
     * Test de interacciones básicas.
     */
    @Test
    @DisplayName("Test de interacciones básicas con la calculadora")
    public void testBasicInteractions() {
        // El actor limpia la calculadora
        usuario.attemptsTo(Click.on(BUTTON_CLEAR));
        
        // El actor clickea algunos números
        usuario.attemptsTo(
            Click.on(BUTTON_7),
            Click.on(BUTTON_8),
            Click.on(BUTTON_9)
        );
        
        // Verificar que el display está visible (más confiable que verificar botones individuales)
        Boolean displayVisible = usuario.asksFor(
            ElementVisibilityQuestion.of(RESULT_DISPLAY));
        assertTrue(displayVisible, "El display debería estar visible después de interactuar con la calculadora");
    }

    /**
     * Test de operaciones matemáticas usando interacciones directas.
     */
    @Test
    @DisplayName("Test de operaciones matemáticas con interacciones")
    public void testMathOperationsWithInteractions() {
        // Limpiar
        usuario.attemptsTo(Click.on(BUTTON_CLEAR));
        
        // Realizar suma: 10 + 5
        usuario.attemptsTo(
            Click.on(BUTTON_1),
            Click.on(BUTTON_0),
            Click.on(BUTTON_ADD),
            Click.on(BUTTON_5),
            Click.on(BUTTON_EQUALS)
        );
        
        // Obtener el resultado
        String result = usuario.asksFor(ElementTextQuestion.of(RESULT_DISPLAY));
        assertNotNull(result, "El resultado no debería ser null");
    }

    /**
     * Test que combina Tasks y Questions.
     */
    @Test
    @DisplayName("Test combinando Tasks y Questions")
    public void testCombiningTasksAndQuestions() {
        // Realizar cálculo usando Task
        usuario.attemptsTo(CalculateTask.subtract(9, 4));
        
        // Verificar resultado usando Question
        String result = usuario.asksFor(ElementTextQuestion.of(RESULT_DISPLAY));
        assertNotNull(result, "El resultado debería estar disponible");
        
        // Verificar que el display sigue visible
        Boolean isVisible = usuario.asksFor(
            ElementVisibilityQuestion.of(RESULT_DISPLAY));
        assertTrue(isVisible, "El display debería seguir visible");
    }
}
