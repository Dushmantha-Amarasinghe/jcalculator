import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    private static Calculator keys(String sequence) {
        Calculator calculator = new Calculator();
        for (String key : sequence.split(" ")) {
            switch (key) {
                case "+":
                case "-":
                case "*":
                case "/":
                    calculator.operator(key.charAt(0));
                    break;
                case "=":
                    calculator.evaluate();
                    break;
                case ".":
                    calculator.decimalPoint();
                    break;
                case "C":
                    calculator.clear();
                    break;
                case "CE":
                    calculator.clearEntry();
                    break;
                case "bk":
                    calculator.backspace();
                    break;
                case "neg":
                    calculator.negate();
                    break;
                case "pct":
                    calculator.percent();
                    break;
                case "inv":
                    calculator.reciprocal();
                    break;
                case "sq":
                    calculator.square();
                    break;
                case "rt":
                    calculator.squareRoot();
                    break;
                default:
                    calculator.digit(key.charAt(0));
            }
        }
        return calculator;
    }

    private static void shows(String expected, String sequence) {
        assertEquals(sequence, expected, keys(sequence).display());
    }

    @Test
    public void startsAtZero() {
        assertEquals("0", new Calculator().display());
        assertEquals("", new Calculator().history());
    }

    @Test
    public void basicOperations() {
        shows("3", "1 + 2 =");
        shows("2", "5 - 3 =");
        shows("42", "6 * 7 =");
        shows("3.5", "7 / 2 =");
        shows("4", "8 / 2 =");
        shows("2.5", "1 0 / 4 =");
    }

    @Test
    public void numbersWithSeveralDigitsAndDecimals() {
        shows("46", "1 2 + 3 4 =");
        shows("4", "1 . 5 + 2 . 5 =");
        shows("0.3", "0 . 1 + 0 . 2 =");
        shows("0.333333333333333", "1 / 3 =");
    }

    @Test
    public void operatorsAreAppliedLeftToRight() {
        shows("9", "2 + 3 + 4 =");
        shows("20", "2 + 3 * 4 =");
        shows("10", "2 * 3 + 4 =");
    }

    @Test
    public void runningResultShowsWhenAnotherOperatorIsPressed() {
        shows("5", "2 + 3 *");
        assertEquals("5 ×", keys("2 + 3 *").history());
    }

    @Test
    public void pressingAnotherOperatorReplacesTheFirst() {
        shows("15", "5 + * 3 =");
    }

    @Test
    public void equalsWithoutASecondNumberUsesTheFirst() {
        shows("10", "5 + =");
        shows("5", "5 =");
    }

    @Test
    public void negativeNumbers() {
        shows("-5", "5 neg");
        shows("-2", "5 neg + 3 =");
        shows("-2", "3 - 5 =");
        shows("-8", "2 neg * 4 =");
        shows("8", "2 neg * 4 neg =");
        shows("5", "5 neg neg");
        shows("0", "neg");
    }

    @Test
    public void divisionByZero() {
        shows("Cannot divide by zero", "6 / 0 =");
        shows("Cannot divide by zero", "5 neg / 0 =");
        shows("undefined", "0 / 0 =");
        shows("Cannot divide by zero", "0 inv");
    }

    @Test
    public void afterAnErrorTheNextDigitStartsFresh() {
        shows("7", "6 / 0 = 7");
        shows("0", "6 / 0 = C");
        shows("Cannot divide by zero", "6 / 0 = +");
        shows("3", "6 / 0 = + 3 =");
    }

    @Test
    public void typingAfterEqualsStartsANewNumber() {
        shows("4", "1 + 2 = 4");
        shows("0.5", "1 + 2 = . 5");
    }

    @Test
    public void operatorAfterEqualsContinuesWithTheResult() {
        shows("7", "1 + 2 = + 4 =");
    }

    @Test
    public void decimalPoint() {
        shows("1.23", "1 . 2 . 3");
        shows("0.5", ". 5");
        shows("1.", "1 .");
        shows("1.5", "1 . 5 + 0 =");
    }

    @Test
    public void leadingZerosAndLength() {
        shows("7", "0 0 7");
        shows("0", "0 0");
        shows("9999999999999999", "9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9");
    }

    @Test
    public void largeAndSmallResultsUseScientificNotation() {
        shows("9.99999999999998E+29", "9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 * 9 9 9 9 9 9 9 9 9 9 9 9 9 9 9 =");
        shows("1E-10", "1 / 1 0 0 0 0 0 0 0 0 0 0 =");
    }

    @Test
    public void singleNumberFunctions() {
        shows("4", "1 6 rt");
        shows("1.4142135623731", "2 rt");
        shows("25", "5 sq");
        shows("0.25", "4 inv");
        shows("0.5", "5 0 pct");
        shows("Invalid input", "4 neg rt");
    }

    @Test
    public void singleNumberFunctionsWorkInsideACalculation() {
        shows("11", "2 + 3 sq =");
        shows("6", "2 + 4 rt * 3 = ");
    }

    @Test
    public void backspace() {
        shows("12", "1 2 3 bk");
        shows("0", "1 bk");
        shows("0", "5 neg bk");
        shows("3", "1 + 2 = bk");
    }

    @Test
    public void clear() {
        shows("0", "1 2 3 C");
        assertEquals("", keys("1 + 2 C").history());
        shows("2", "1 + 2 C 2");
        shows("1", "1 + 2 C 1 =");
    }

    @Test
    public void clearEntryKeepsTheCalculation() {
        shows("4", "1 + 2 CE 3 =");
        shows("0", "1 2 CE");
    }

    @Test
    public void historyLine() {
        assertEquals("1 +", keys("1 +").history());
        assertEquals("1 + 2 =", keys("1 + 2 =").history());
        assertEquals("8 − 3 =", keys("8 - 3 =").history());
        assertEquals("6 ÷ 3 =", keys("6 / 3 =").history());
        assertEquals("", keys("1 + 2 = 4").history());
    }
}
