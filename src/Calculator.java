import java.math.BigDecimal;
import java.math.MathContext;

public class Calculator {

    private static final int MAX_DIGITS = 16;
    private static final MathContext PRECISION = new MathContext(15);
    private static final BigDecimal BIG = new BigDecimal("1E15");
    private static final BigDecimal SMALL = new BigDecimal("1E-9");

    private String entry = "0";
    private BigDecimal accumulator;
    private char pendingOperator;
    private boolean replaceEntry = true;
    private String history = "";
    private String error;

    public String display() {
        return error != null ? error : entry;
    }

    public String history() {
        return history;
    }

    public void digit(char digit) {
        if (digit < '0' || digit > '9') {
            return;
        }
        if (error != null) {
            clear();
        }
        if (replaceEntry || entry.equals("0")) {
            if (replaceEntry && pendingOperator == 0) {
                history = "";
            }
            entry = String.valueOf(digit);
            replaceEntry = false;
        } else if (digitCount() < MAX_DIGITS) {
            entry += digit;
        }
    }

    public void decimalPoint() {
        if (error != null) {
            clear();
        }
        if (replaceEntry) {
            if (pendingOperator == 0) {
                history = "";
            }
            entry = "0.";
            replaceEntry = false;
        } else if (!entry.contains(".")) {
            entry += ".";
        }
    }

    public void operator(char operator) {
        if (error != null) {
            return;
        }
        if (pendingOperator != 0 && !replaceEntry) {
            if (!calculate(value())) {
                return;
            }
        } else if (pendingOperator == 0) {
            accumulator = value();
        }
        pendingOperator = operator;
        replaceEntry = true;
        history = format(accumulator) + " " + symbol(operator);
    }

    public void evaluate() {
        if (error != null || pendingOperator == 0) {
            return;
        }
        BigDecimal right = value();
        String line = format(accumulator) + " " + symbol(pendingOperator) + " " + format(right) + " =";
        if (!calculate(right)) {
            return;
        }
        history = line;
        pendingOperator = 0;
        replaceEntry = true;
    }

    public void clear() {
        entry = "0";
        accumulator = null;
        pendingOperator = 0;
        replaceEntry = true;
        history = "";
        error = null;
    }

    public void clearEntry() {
        if (error != null) {
            clear();
            return;
        }
        entry = "0";
        replaceEntry = false;
        if (pendingOperator == 0) {
            history = "";
        }
    }

    public void backspace() {
        if (error != null) {
            clear();
            return;
        }
        if (replaceEntry) {
            return;
        }
        entry = entry.substring(0, entry.length() - 1);
        if (entry.isEmpty() || entry.equals("-")) {
            entry = "0";
        }
    }

    public void negate() {
        if (error != null || value().signum() == 0) {
            return;
        }
        entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
    }

    public void percent() {
        if (error == null) {
            show(value().movePointLeft(2));
        }
    }

    public void reciprocal() {
        if (error != null) {
            return;
        }
        BigDecimal value = value();
        if (value.signum() == 0) {
            fail("Cannot divide by zero");
            return;
        }
        show(BigDecimal.ONE.divide(value, PRECISION));
    }

    public void square() {
        if (error == null) {
            BigDecimal value = value();
            show(value.multiply(value));
        }
    }

    public void squareRoot() {
        if (error != null) {
            return;
        }
        BigDecimal value = value();
        if (value.signum() < 0) {
            fail("Invalid input");
            return;
        }
        show(value.sqrt(PRECISION));
    }

    private boolean calculate(BigDecimal right) {
        switch (pendingOperator) {
            case '+':
                accumulator = accumulator.add(right);
                break;
            case '-':
                accumulator = accumulator.subtract(right);
                break;
            case '*':
                accumulator = accumulator.multiply(right);
                break;
            default:
                if (right.signum() == 0) {
                    fail(accumulator.signum() == 0 ? "undefined" : "Cannot divide by zero");
                    return false;
                }
                accumulator = accumulator.divide(right, PRECISION);
        }
        accumulator = accumulator.round(PRECISION);
        entry = format(accumulator);
        return true;
    }

    private void show(BigDecimal result) {
        entry = format(result);
        replaceEntry = true;
        if (pendingOperator == 0) {
            history = "";
        }
    }

    private void fail(String message) {
        clear();
        error = message;
    }

    private BigDecimal value() {
        return new BigDecimal(entry);
    }

    private int digitCount() {
        int count = 0;
        for (char c : entry.toCharArray()) {
            if (Character.isDigit(c)) {
                count++;
            }
        }
        return count;
    }

    private static String symbol(char operator) {
        switch (operator) {
            case '-':
                return "−";
            case '*':
                return "×";
            case '/':
                return "÷";
            default:
                return "+";
        }
    }

    static String format(BigDecimal number) {
        BigDecimal rounded = number.round(PRECISION);
        if (rounded.signum() == 0) {
            return "0";
        }
        rounded = rounded.stripTrailingZeros();
        BigDecimal size = rounded.abs();
        if (size.compareTo(BIG) >= 0 || size.compareTo(SMALL) < 0) {
            return rounded.toString();
        }
        return rounded.toPlainString();
    }
}
