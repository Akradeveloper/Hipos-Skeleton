package com.hipos.automation.screenplay.targets;

import org.openqa.selenium.By;

/**
 * Targets para la aplicación Calculadora.
 * 
 * <p>Esta clase centraliza todos los targets (localizadores) de la calculadora
 * para facilitar su reutilización y mantenimiento.</p>
 * 
 * @author Hipos Automation
 * @version 1.0.0
 */
public class CalculatorTargets {

    // Botones de números - usando XPath que funciona con la Calculadora de Windows UWP
    public static final Target BUTTON_0 = Target.the("botón 0")
            .located(By.xpath("//Button[@Name='0' or @AutomationId='num0Button']"));
    public static final Target BUTTON_1 = Target.the("botón 1")
            .located(By.xpath("//Button[@Name='1' or @AutomationId='num1Button']"));
    public static final Target BUTTON_2 = Target.the("botón 2")
            .located(By.xpath("//Button[@Name='2' or @AutomationId='num2Button']"));
    public static final Target BUTTON_3 = Target.the("botón 3")
            .located(By.xpath("//Button[@Name='3' or @AutomationId='num3Button']"));
    public static final Target BUTTON_4 = Target.the("botón 4")
            .located(By.xpath("//Button[@Name='4' or @AutomationId='num4Button']"));
    public static final Target BUTTON_5 = Target.the("botón 5")
            .located(By.xpath("//Button[@Name='5' or @AutomationId='num5Button']"));
    public static final Target BUTTON_6 = Target.the("botón 6")
            .located(By.xpath("//Button[@Name='6' or @AutomationId='num6Button']"));
    public static final Target BUTTON_7 = Target.the("botón 7")
            .located(By.xpath("//Button[@Name='7' or @AutomationId='num7Button']"));
    public static final Target BUTTON_8 = Target.the("botón 8")
            .located(By.xpath("//Button[@Name='8' or @AutomationId='num8Button']"));
    public static final Target BUTTON_9 = Target.the("botón 9")
            .located(By.xpath("//Button[@Name='9' or @AutomationId='num9Button']"));

    // Botones de operaciones - usando XPath con múltiples opciones
    public static final Target BUTTON_ADD = Target.the("botón de suma")
            .located(By.xpath("//Button[@Name='+' or @AutomationId='plusButton' or contains(@Name, 'Plus')]"));
    public static final Target BUTTON_SUBTRACT = Target.the("botón de resta")
            .located(By.xpath("//Button[@Name='−' or @Name='-' or @AutomationId='minusButton' or contains(@Name, 'Minus')]"));
    public static final Target BUTTON_MULTIPLY = Target.the("botón de multiplicación")
            .located(By.xpath("//Button[@Name='×' or @Name='*' or @AutomationId='multiplyButton' or contains(@Name, 'Multiply')]"));
    public static final Target BUTTON_DIVIDE = Target.the("botón de división")
            .located(By.xpath("//Button[@Name='÷' or @Name='/' or @AutomationId='divideButton' or contains(@Name, 'Divide')]"));
    public static final Target BUTTON_EQUALS = Target.the("botón de igual")
            .located(By.xpath("//Button[@Name='=' or @AutomationId='equalButton' or contains(@Name, 'Equals')]"));
    public static final Target BUTTON_CLEAR = Target.the("botón de limpiar")
            .located(By.xpath("//Button[@Name='C' or @Name='Clear' or @AutomationId='clearButton' or contains(@Name, 'Clear')]"));

    // Display de resultados - usando XPath que busca el elemento de resultado
    public static final Target RESULT_DISPLAY = Target.the("display de resultado")
            .located(By.xpath("//Text[contains(@AutomationId, 'Result') or contains(@Name, 'Display') or @AutomationId='CalculatorResults'] | //Edit[contains(@AutomationId, 'Result')]"));

    /**
     * Obtiene el target del botón de número especificado.
     * 
     * @param number el número (0-9)
     * @return el Target del botón
     */
    public static Target getNumberButton(int number) {
        switch (number) {
            case 0: return BUTTON_0;
            case 1: return BUTTON_1;
            case 2: return BUTTON_2;
            case 3: return BUTTON_3;
            case 4: return BUTTON_4;
            case 5: return BUTTON_5;
            case 6: return BUTTON_6;
            case 7: return BUTTON_7;
            case 8: return BUTTON_8;
            case 9: return BUTTON_9;
            default:
                throw new IllegalArgumentException("Número inválido: " + number);
        }
    }
}
