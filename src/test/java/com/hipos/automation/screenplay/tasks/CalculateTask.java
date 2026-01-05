package com.hipos.automation.screenplay.tasks;

import com.hipos.automation.screenplay.interactions.Click;
import com.hipos.automation.screenplay.interactions.Wait;
import com.hipos.automation.screenplay.targets.Target;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.By;


/**
 * Task de ejemplo para realizar cálculos en la calculadora.
 * 
 * <p>Este es un ejemplo de una Task más compleja que combina múltiples interacciones
 * para realizar una operación matemática completa.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Actor usuario = createActor("Usuario");
 * usuario.attemptsTo(CalculateTask.add(5, 3));
 * </pre>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class CalculateTask implements Task {

    private final int firstNumber;
    private final int secondNumber;
    private final String operation;
    
    // Targets para la calculadora - usando XPath que funciona con la Calculadora de Windows UWP
    private static final Target BUTTON_CLEAR = Target.the("botón de limpiar")
            .located(By.xpath("//Button[@Name='C' or @Name='Clear' or @AutomationId='clearButton' or contains(@Name, 'Clear')]"));
    private static final Target BUTTON_EQUALS = Target.the("botón de igual")
            .located(By.xpath("//Button[@Name='=' or @AutomationId='equalButton' or contains(@Name, 'Equals')]"));
    
    // Botones de operaciones
    private static final Target BUTTON_ADD = Target.the("botón de suma")
            .located(By.xpath("//Button[@Name='+' or @AutomationId='plusButton' or contains(@Name, 'Plus')]"));
    private static final Target BUTTON_SUBTRACT = Target.the("botón de resta")
            .located(By.xpath("//Button[@Name='−' or @Name='-' or @AutomationId='minusButton' or contains(@Name, 'Minus')]"));

    /**
     * Constructor privado. Usar los métodos estáticos para crear instancias.
     * 
     * @param firstNumber primer número
     * @param secondNumber segundo número
     * @param operation la operación a realizar ("add", "subtract", etc.)
     */
    private CalculateTask(int firstNumber, int secondNumber, String operation) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operation = operation;
    }

    /**
     * Crea una Task para realizar una suma.
     * 
     * @param a primer número
     * @param b segundo número
     * @return una instancia de CalculateTask
     */
    public static CalculateTask add(int a, int b) {
        return new CalculateTask(a, b, "add");
    }

    /**
     * Crea una Task para realizar una resta.
     * 
     * @param a primer número
     * @param b segundo número
     * @return una instancia de CalculateTask
     */
    public static CalculateTask subtract(int a, int b) {
        return new CalculateTask(a, b, "subtract");
    }

    /**
     * Obtiene el Target del botón de número.
     * 
     * @param number el número (0-9)
     * @return el Target del botón
     */
    private Target getNumberButton(int number) {
        if (number < 0 || number > 9) {
            throw new IllegalArgumentException("Número inválido: " + number);
        }
        // Usar XPath que funciona con la Calculadora de Windows UWP
        return Target.the("botón " + number)
                .located(By.xpath(String.format("//Button[@Name='%d' or @AutomationId='num%dButton']", number, number)));
    }

    /**
     * Obtiene el Target del botón de operación.
     * 
     * @return el Target del botón de operación
     */
    private Target getOperationButton() {
        switch (operation) {
            case "add":
                return BUTTON_ADD;
            case "subtract":
                return BUTTON_SUBTRACT;
            default:
                throw new IllegalArgumentException("Operación inválida: " + operation);
        }
    }

    /**
     * Ejecuta la tarea de cálculo.
     * 
     * @param actor el actor que realiza la tarea
     */
    @Override
    public <T extends Actor> void performAs(T actor) {
        // Limpiar la calculadora
        actor.attemptsTo(Click.on(BUTTON_CLEAR));
        
        // Clickear el primer número (solo funciona para números de un dígito en este ejemplo)
        if (firstNumber >= 0 && firstNumber <= 9) {
            actor.attemptsTo(Click.on(getNumberButton(firstNumber)));
        }
        
        // Clickear la operación
        actor.attemptsTo(Click.on(getOperationButton()));
        
        // Clickear el segundo número
        if (secondNumber >= 0 && secondNumber <= 9) {
            actor.attemptsTo(Click.on(getNumberButton(secondNumber)));
        }
        
        // Clickear igual
        actor.attemptsTo(Click.on(BUTTON_EQUALS));
        
        // Esperar un momento para que el resultado se muestre
        actor.attemptsTo(Wait.forSeconds(1));
    }
}
